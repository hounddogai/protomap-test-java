package com.acme.finance.ops.creditreconciler;

import com.acme.budgeting.v1.BudgetQueryServiceGrpc;
import com.acme.budgeting.v1.CountBudgetsRequest;
import com.acme.contracts.v1.RenewalWorkflowServiceGrpc;
import com.acme.contracts.v1.StartRenewalWorkflowRequest;
import com.acme.expenses.v1.InspectReceiptWorkflowRequest;
import com.acme.expenses.v1.ReceiptWorkflowServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.procurement.v1.CancelPurchaseOrderWorkflowRequest;
import com.acme.procurement.v1.PurchaseOrder;
import com.acme.procurement.v1.PurchaseOrderWorkflowServiceGrpc;
import java.util.Map;

/** Reads acme.contracts.v1.RenewalWorkflowService/StartRenewalWorkflow and hands what it keeps to the handoff of its kind. */
final class ReplayRenewalWorkflowId {
    private ReplayRenewalWorkflowId() {}

    /** What the job keeps of each StartRenewalWorkflow response. */
    record Extract(String renewalId, String message, String outcomeMessage) {}

    /** Where the job hands each snapshot. */
    interface Handoff {
        void push(Extract snapshot);
    }

    /** Hands snapshots to acme.budgeting.v1.BudgetQueryService. */
    static final class BudgetQueryHandoff implements Handoff {
        private final BudgetQueryServiceGrpc.BudgetQueryServiceBlockingStub stub;

        BudgetQueryHandoff(ChannelRegistry channels) {
            this.stub = BudgetQueryServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetQueryService"));
        }

        @Override
        public void push(Extract snapshot) {
            stub.countBudgets(CountBudgetsRequest.newBuilder()
                    .setOrderBy(snapshot.renewalId())
                    .setFilter(CountBudgetsRequest.Filter.newBuilder().setQuery(snapshot.message()).setRegion(snapshot.outcomeMessage()))
                    .build());
        }
    }

    /** Writes snapshots to acme.expenses.v1.ReceiptWorkflowService. */
    static final class ReceiptWorkflowHandoff implements Handoff {
        private final ReceiptWorkflowServiceGrpc.ReceiptWorkflowServiceBlockingStub stub;

        ReceiptWorkflowHandoff(ChannelRegistry channels) {
            this.stub = ReceiptWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ReceiptWorkflowService"));
        }

        @Override
        public void push(Extract snapshot) {
            stub.inspectReceiptWorkflow(InspectReceiptWorkflowRequest.newBuilder()
                    .setReceiptId(snapshot.message())
                    .build());
        }
    }

    /** Passes snapshots to acme.procurement.v1.PurchaseOrderWorkflowService. */
    static final class PurchaseOrderWorkflowHandoff implements Handoff {
        private final PurchaseOrderWorkflowServiceGrpc.PurchaseOrderWorkflowServiceBlockingStub stub;

        PurchaseOrderWorkflowHandoff(ChannelRegistry channels) {
            this.stub = PurchaseOrderWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseOrderWorkflowService"));
        }

        @Override
        public void push(Extract snapshot) {
            stub.cancelPurchaseOrderWorkflow(CancelPurchaseOrderWorkflowRequest.newBuilder()
                    .setPurchaseOrder(PurchaseOrder.newBuilder().setNumber(snapshot.renewalId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = RenewalWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.RenewalWorkflowService"));
        var found = source.startRenewalWorkflow(StartRenewalWorkflowRequest.newBuilder().setReason("primary-replay-renewal-workflow-id").build());
        Extract snapshot = new Extract(
                found.getRenewal().getRenewalId(),
                found.getResult().getMessage(),
                found.getOutcome().getMessage());
        Map<String, Handoff> registry = Map.of(
                "budget-query", new BudgetQueryHandoff(channels),
                "receipt-workflow", new ReceiptWorkflowHandoff(channels),
                "purchase-order-workflow", new PurchaseOrderWorkflowHandoff(channels));
        registry.get("receipt-workflow").push(snapshot);
    }
}
