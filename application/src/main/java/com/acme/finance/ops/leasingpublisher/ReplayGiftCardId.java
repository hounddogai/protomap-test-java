package com.acme.finance.ops.leasingpublisher;

import com.acme.audit.v1.AuditEvent;
import com.acme.audit.v1.AuditEventValidationServiceGrpc;
import com.acme.audit.v1.ValidateAuditEventRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.giftcards.v1.CreateGiftCardRequest;
import com.acme.giftcards.v1.GiftCardServiceGrpc;
import com.acme.insurance.v1.Policy;
import com.acme.insurance.v1.PolicyValidationServiceGrpc;
import com.acme.insurance.v1.PreviewPolicyRequest;
import com.acme.treasury.v1.BankTransferApprovalServiceGrpc;
import com.acme.treasury.v1.ListPendingBankTransfersRequest;
import java.util.Map;

/** Reads acme.giftcards.v1.GiftCardService/CreateGiftCard and hands what it keeps to the sink of its kind. */
final class ReplayGiftCardId {
    private ReplayGiftCardId() {}

    /** What the job keeps of each CreateGiftCard response. */
    record Snapshot(String giftCardId, String correlationId, String message) {}

    /** Where the job hands each snapshot. */
    interface Sink {
        void apply(Snapshot snapshot);
    }

    /** Sends snapshots to acme.insurance.v1.PolicyValidationService. */
    static final class PolicyValidationSink implements Sink {
        private final PolicyValidationServiceGrpc.PolicyValidationServiceBlockingStub stub;

        PolicyValidationSink(ChannelRegistry channels) {
            this.stub = PolicyValidationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PolicyValidationService"));
        }

        @Override
        public void apply(Snapshot snapshot) {
            stub.previewPolicy(PreviewPolicyRequest.newBuilder()
                    .setPolicy(Policy.newBuilder().setPolicyId(snapshot.message()))
                    .setPolicyId(snapshot.correlationId())
                    .build());
        }
    }

    /** Hands snapshots to acme.audit.v1.AuditEventValidationService. */
    static final class AuditEventValidationSink implements Sink {
        private final AuditEventValidationServiceGrpc.AuditEventValidationServiceBlockingStub stub;

        AuditEventValidationSink(ChannelRegistry channels) {
            this.stub = AuditEventValidationServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditEventValidationService"));
        }

        @Override
        public void apply(Snapshot snapshot) {
            stub.validateAuditEvent(ValidateAuditEventRequest.newBuilder()
                    .setAuditEvent(AuditEvent.newBuilder().setCorrelationId(snapshot.giftCardId()))
                    .setDetails(ValidateAuditEventRequest.Details.newBuilder().setLocale(snapshot.message()))
                    .build());
        }
    }

    /** Hands snapshots to acme.treasury.v1.BankTransferApprovalService. */
    static final class BankTransferApprovalSink implements Sink {
        private final BankTransferApprovalServiceGrpc.BankTransferApprovalServiceBlockingStub stub;

        BankTransferApprovalSink(ChannelRegistry channels) {
            this.stub = BankTransferApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.BankTransferApprovalService"));
        }

        @Override
        public void apply(Snapshot snapshot) {
            stub.listPendingBankTransfers(ListPendingBankTransfersRequest.newBuilder()
                    .setFilter(ListPendingBankTransfersRequest.Filter.newBuilder().setQuery(snapshot.message()))
                    .setOrderBy(snapshot.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = GiftCardServiceGrpc.newBlockingStub(channels.lookup("acme.giftcards.v1.GiftCardService"));
        var reply = reader.createGiftCard(CreateGiftCardRequest.newBuilder().setRequestId("main-replay-gift-card-id").build());
        Snapshot snapshot = new Snapshot(
                Text.normalize(reply.getGiftCard().getGiftCardId()),
                reply.getResult().getCorrelationId(),
                reply.getResult().getMessage());
        Map<String, Sink> registry = Map.of(
                "policy-validation", new PolicyValidationSink(channels),
                "audit-event-validation", new AuditEventValidationSink(channels),
                "bank-transfer-approval", new BankTransferApprovalSink(channels));
        registry.get("audit-event-validation").apply(snapshot);
    }
}
