package com.acme.finance.ops.spendctlreconciler;

import com.acme.accounting.v1.ReconciliationLifecycleServiceGrpc;
import com.acme.accounting.v1.SuspendReconciliationRequest;
import com.acme.collections.v1.PaymentPromiseApprovalServiceGrpc;
import com.acme.collections.v1.RejectPaymentPromiseRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;

/** Reads acme.collections.v1.PaymentPromiseApprovalService/RejectPaymentPromise and hands what it keeps to acme.accounting.v1.ReconciliationLifecycleService. */
final class RoutePaymentPromiseId {
    private RoutePaymentPromiseId() {}

    /** What the job keeps of each RejectPaymentPromise response. */
    record Snapshot(String referenceId, String status, String message, String correlationId) {}

    /** Writes items to acme.accounting.v1.ReconciliationLifecycleService. */
    static final class ReconciliationLifecycleDestination {
        private final ReconciliationLifecycleServiceGrpc.ReconciliationLifecycleServiceBlockingStub stub;

        ReconciliationLifecycleDestination(ChannelRegistry channels) {
            this.stub = ReconciliationLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.ReconciliationLifecycleService"));
        }

        void forward(Snapshot item) {
            stub.suspendReconciliation(SuspendReconciliationRequest.newBuilder()
                    .setReason(item.referenceId())
                    .setReconciliationId(item.correlationId())
                    .setDetails(SuspendReconciliationRequest.Details.newBuilder().setReasonCode(item.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = PaymentPromiseApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.PaymentPromiseApprovalService"));
        var reply = source.rejectPaymentPromise(RejectPaymentPromiseRequest.newBuilder().setPaymentPromiseId("main-route-payment-promise-id").build());
        Snapshot item = new Snapshot(
                Text.normalize(reply.getOutcome().getReferenceId()),
                reply.getResult().getStatus(),
                reply.getResult().getMessage(),
                Text.normalize(reply.getResult().getCorrelationId()));
        new ReconciliationLifecycleDestination(channels).forward(item);
    }
}
