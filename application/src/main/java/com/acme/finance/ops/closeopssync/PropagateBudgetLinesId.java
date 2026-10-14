package com.acme.finance.ops.closeopssync;

import com.acme.budgeting.v1.BudgetLineQueryServiceGrpc;
import com.acme.budgeting.v1.FindBudgetLinesRequest;
import com.acme.contracts.v1.RenewalWorkflowServiceGrpc;
import com.acme.contracts.v1.StartRenewalWorkflowRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.GetLoanApprovalStatusRequest;
import com.acme.lending.v1.LoanApprovalServiceGrpc;
import com.acme.treasury.v1.FxHedgeWorkflowServiceGrpc;
import com.acme.treasury.v1.InspectFxHedgeWorkflowRequest;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.budgeting.v1.BudgetLineQueryService/FindBudgetLines and hands what it keeps to the destination of its kind. */
final class PropagateBudgetLinesId {
    private PropagateBudgetLinesId() {}

    /** What the job keeps of each FindBudgetLines response. */
    record Extract(String correlationId, String status) {}

    /** Where the job hands each item. */
    interface Destination {
        void deliver(Extract item);
    }

    /** Writes items to acme.contracts.v1.RenewalWorkflowService. */
    static final class RenewalWorkflowDestination implements Destination {
        private final RenewalWorkflowServiceGrpc.RenewalWorkflowServiceBlockingStub stub;

        RenewalWorkflowDestination(ChannelRegistry channels) {
            this.stub = RenewalWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.RenewalWorkflowService"));
        }

        @Override
        public void deliver(Extract item) {
            stub.startRenewalWorkflow(StartRenewalWorkflowRequest.newBuilder()
                    .setDetails(StartRenewalWorkflowRequest.Details.newBuilder().setStep(item.status()))
                    .build());
        }
    }

    /** Passes items to acme.lending.v1.LoanApprovalService. */
    static final class LoanApprovalDestination implements Destination {
        private final LoanApprovalServiceGrpc.LoanApprovalServiceBlockingStub stub;

        LoanApprovalDestination(ChannelRegistry channels) {
            this.stub = LoanApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.LoanApprovalService"));
        }

        @Override
        public void deliver(Extract item) {
            stub.getLoanApprovalStatus(GetLoanApprovalStatusRequest.newBuilder()
                    .setLoanId(item.correlationId())
                    .build());
        }
    }

    /** Sends items to acme.treasury.v1.FxHedgeWorkflowService. */
    static final class FxHedgeWorkflowDestination implements Destination {
        private final FxHedgeWorkflowServiceGrpc.FxHedgeWorkflowServiceBlockingStub stub;

        FxHedgeWorkflowDestination(ChannelRegistry channels) {
            this.stub = FxHedgeWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.FxHedgeWorkflowService"));
        }

        @Override
        public void deliver(Extract item) {
            stub.inspectFxHedgeWorkflow(InspectFxHedgeWorkflowRequest.newBuilder()
                    .setFxHedgeId(item.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = BudgetLineQueryServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetLineQueryService"));
        var reply = origin.findBudgetLines(FindBudgetLinesRequest.newBuilder().setOrderBy("current-propagate-budget-lines-id").build());
        Extract item = new Extract(
                Text.normalize(reply.getResult().getCorrelationId()),
                reply.getResult().getStatus());
        Map<String, Supplier<Destination>> factories = Map.of(
                "renewal-workflow", () -> new RenewalWorkflowDestination(channels),
                "loan-approval", () -> new LoanApprovalDestination(channels),
                "fx-hedge-workflow", () -> new FxHedgeWorkflowDestination(channels));
        factories.get("renewal-workflow").get().deliver(item);
    }
}
