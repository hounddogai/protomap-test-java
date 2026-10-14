package com.acme.finance.ops.regreportmirror;

import com.acme.billing.v1.GetPaymentTermApprovalStatusRequest;
import com.acme.billing.v1.PaymentTermApprovalServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.PostingBatchNotificationServiceGrpc;
import com.acme.ledger.v1.SubscribePostingBatchUpdatesRequest;
import com.acme.procurement.v1.ExplainPurchaseOrderDecisionRequest;
import com.acme.procurement.v1.PurchaseOrder;
import com.acme.procurement.v1.PurchaseOrderValidationServiceGrpc;
import com.acme.seating.v1.PeekSeatMapRequest;
import com.acme.seating.v1.SeatMapQueryServiceGrpc;

/** Reads acme.billing.v1.PaymentTermApprovalService/GetPaymentTermApprovalStatus and hands what it keeps to the handoff of its kind. */
final class HandOffPaymentTermApprovalStatusStatus {
    private HandOffPaymentTermApprovalStatusStatus() {}

    /** What the job keeps of each GetPaymentTermApprovalStatus response. */
    record Fields(String status, String paymentTermId, String correlationId, String message) {}

    /** Where the job hands each row. */
    interface Handoff {
        void forward(Fields row);
    }

    /** Writes rows to acme.ledger.v1.PostingBatchNotificationService. */
    static final class PostingBatchNotificationHandoff implements Handoff {
        private final PostingBatchNotificationServiceGrpc.PostingBatchNotificationServiceBlockingStub stub;

        PostingBatchNotificationHandoff(ChannelRegistry channels) {
            this.stub = PostingBatchNotificationServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.PostingBatchNotificationService"));
        }

        @Override
        public void forward(Fields row) {
            stub.subscribePostingBatchUpdates(SubscribePostingBatchUpdatesRequest.newBuilder()
                    .setReason(row.correlationId())
                    .build());
        }
    }

    /** Sends rows to acme.seating.v1.SeatMapQueryService. */
    static final class SeatMapQueryHandoff implements Handoff {
        private final SeatMapQueryServiceGrpc.SeatMapQueryServiceBlockingStub stub;

        SeatMapQueryHandoff(ChannelRegistry channels) {
            this.stub = SeatMapQueryServiceGrpc.newBlockingStub(channels.lookup("acme.seating.v1.SeatMapQueryService"));
        }

        @Override
        public void forward(Fields row) {
            stub.peekSeatMap(PeekSeatMapRequest.newBuilder().setSeatMapId(row.message()).build());
        }
    }

    /** Writes rows to acme.procurement.v1.PurchaseOrderValidationService. */
    static final class PurchaseOrderValidationHandoff implements Handoff {
        private final PurchaseOrderValidationServiceGrpc.PurchaseOrderValidationServiceBlockingStub stub;

        PurchaseOrderValidationHandoff(ChannelRegistry channels) {
            this.stub = PurchaseOrderValidationServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseOrderValidationService"));
        }

        @Override
        public void forward(Fields row) {
            stub.explainPurchaseOrderDecision(ExplainPurchaseOrderDecisionRequest.newBuilder()
                    .setPurchaseOrder(PurchaseOrder.newBuilder().setNotes(row.message()).setPurchaseOrderId(row.status()))
                    .setPurchaseOrderId(row.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = PaymentTermApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.PaymentTermApprovalService"));
        var found = origin.getPaymentTermApprovalStatus(GetPaymentTermApprovalStatusRequest.newBuilder().setPaymentTermId("nightly-hand-off-payment-term-approval-status-status").build());
        Fields row = new Fields(
                found.getResult().getStatus(),
                found.getPaymentTerm().getPaymentTermId(),
                found.getResult().getCorrelationId(),
                found.getResult().getMessage());
        Handoff[] chain = {
            new PostingBatchNotificationHandoff(channels),
            new SeatMapQueryHandoff(channels),
            new PurchaseOrderValidationHandoff(channels)
        };
        chain[2].forward(row);
    }
}
