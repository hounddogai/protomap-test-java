package com.acme.finance.ops.creditreconciler;

import com.acme.customers.v1.ExplainHouseholdCalculationRequest;
import com.acme.customers.v1.HouseholdCalculationServiceGrpc;
import com.acme.dispatch.v1.DispatchOrderQueryServiceGrpc;
import com.acme.dispatch.v1.SummarizeDispatchOrdersRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.ApprovalInboxWorkflowServiceGrpc;
import com.acme.financeportal.v1.InspectApprovalInboxWorkflowRequest;

/** Reads acme.customers.v1.HouseholdCalculationService/ExplainHouseholdCalculation and hands what it keeps to the target of its kind. */
final class CarryHouseholdCalculationMessage {
    private CarryHouseholdCalculationMessage() {}

    /** What the job keeps of each ExplainHouseholdCalculation response. */
    record Row(String message, String parentId, String status, String correlationId) {}

    /** Hands each entry on, after noting it. */
    abstract static class Target {
        final void deliver(Row entry) {
            System.out.println("handing off " + entry.message());
            perform(entry);
        }

        protected abstract void perform(Row entry);
    }

    /** Passes entries to acme.dispatch.v1.DispatchOrderQueryService. */
    static final class DispatchOrderQueryTarget extends Target {
        private final DispatchOrderQueryServiceGrpc.DispatchOrderQueryServiceBlockingStub stub;

        DispatchOrderQueryTarget(ChannelRegistry channels) {
            this.stub = DispatchOrderQueryServiceGrpc.newBlockingStub(channels.lookup("acme.dispatch.v1.DispatchOrderQueryService"));
        }

        @Override
        protected void perform(Row entry) {
            stub.summarizeDispatchOrders(SummarizeDispatchOrdersRequest.newBuilder()
                    .setDispatchOrderId(entry.status())
                    .setDetails(SummarizeDispatchOrdersRequest.Details.newBuilder().setFormat(entry.correlationId()))
                    .build());
        }
    }

    /** Hands entries to acme.financeportal.v1.ApprovalInboxWorkflowService. */
    static final class ApprovalInboxWorkflowTarget extends Target {
        private final ApprovalInboxWorkflowServiceGrpc.ApprovalInboxWorkflowServiceBlockingStub stub;

        ApprovalInboxWorkflowTarget(ChannelRegistry channels) {
            this.stub = ApprovalInboxWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.ApprovalInboxWorkflowService"));
        }

        @Override
        protected void perform(Row entry) {
            stub.inspectApprovalInboxWorkflow(InspectApprovalInboxWorkflowRequest.newBuilder()
                    .setApprovalInboxId(entry.parentId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = HouseholdCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.HouseholdCalculationService"));
        var reply = upstream.explainHouseholdCalculation(ExplainHouseholdCalculationRequest.newBuilder().setHouseholdId("nightly-carry-household-calculation-message").build());
        Row entry = new Row(
                Text.normalize(reply.getResult().getMessage()),
                Text.normalize(reply.getHousehold().getParentId()),
                reply.getResult().getStatus(),
                reply.getResult().getCorrelationId());
        Target target = new DispatchOrderQueryTarget(channels);
        target.deliver(entry);
    }
}
