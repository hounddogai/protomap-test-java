package com.acme.finance.ops.fpnareplicator;

import com.acme.budgeting.v1.BudgetLine;
import com.acme.budgeting.v1.BudgetLineWorkflowServiceGrpc;
import com.acme.budgeting.v1.RetryBudgetLineWorkflowRequest;
import com.acme.collections.v1.PaymentPromiseWorkflowServiceGrpc;
import com.acme.collections.v1.SignalPaymentPromiseWorkflowRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;

/** Reads acme.collections.v1.PaymentPromiseWorkflowService/SignalPaymentPromiseWorkflow and hands what it keeps to acme.budgeting.v1.BudgetLineWorkflowService. */
final class RelayPaymentPromiseWorkflowMessage {
    private RelayPaymentPromiseWorkflowMessage() {}

    /** What the job keeps of each SignalPaymentPromiseWorkflow response. */
    record Fields(String message, String correlationId, String paymentPromiseId, String outcomeMessage) {}

    /** Writes items to acme.budgeting.v1.BudgetLineWorkflowService. */
    static final class BudgetLineWorkflowTarget {
        private final BudgetLineWorkflowServiceGrpc.BudgetLineWorkflowServiceBlockingStub stub;

        BudgetLineWorkflowTarget(ChannelRegistry channels) {
            this.stub = BudgetLineWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetLineWorkflowService"));
        }

        void forward(Fields item) {
            stub.retryBudgetLineWorkflow(RetryBudgetLineWorkflowRequest.newBuilder()
                    .setBudgetLine(BudgetLine.newBuilder().setBudgetLineId(item.outcomeMessage()).setNumber(item.correlationId()))
                    .setDetails(RetryBudgetLineWorkflowRequest.Details.newBuilder().setInitiatedBy(item.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = PaymentPromiseWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.PaymentPromiseWorkflowService"));
        var reply = upstream.signalPaymentPromiseWorkflow(SignalPaymentPromiseWorkflowRequest.newBuilder().setPaymentPromiseId("primary-relay-payment-promise-workflow-message").build());
        Fields item = new Fields(
                Text.normalize(reply.getResult().getMessage()),
                reply.getResult().getCorrelationId(),
                reply.getPaymentPromise().getPaymentPromiseId(),
                Text.normalize(reply.getOutcome().getMessage()));
        new BudgetLineWorkflowTarget(channels).forward(item);
    }
}
