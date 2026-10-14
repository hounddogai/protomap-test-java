package com.acme.finance.ops.creditrelay;

import com.acme.audit.v1.AuditTrail;
import com.acme.audit.v1.AuditTrailValidationServiceGrpc;
import com.acme.audit.v1.NormalizeAuditTrailRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.helpdesk.v1.QuoteTicketRequest;
import com.acme.helpdesk.v1.TicketCalculationServiceGrpc;
import com.acme.insurance.v1.Claim;
import com.acme.insurance.v1.ClaimCalculationServiceGrpc;
import com.acme.insurance.v1.SimulateClaimRequest;
import com.acme.ledger.v1.NotifyPostingBatchWatchersRequest;
import com.acme.ledger.v1.PostingBatchNotificationServiceGrpc;

/** Reads acme.helpdesk.v1.TicketCalculationService/QuoteTicket and hands what it keeps to the sink of its kind. */
final class ForwardTicketMessage {
    private ForwardTicketMessage() {}

    /** What the job keeps of each QuoteTicket response. */
    record Snapshot(String message, String correlationId, String currencyCode, String status) {}

    /** Hands each snapshot on, after noting it. */
    abstract static class Sink {
        final void write(Snapshot snapshot) {
            System.out.println("handing off " + snapshot.message());
            perform(snapshot);
        }

        protected abstract void perform(Snapshot snapshot);
    }

    /** Sends snapshots to acme.insurance.v1.ClaimCalculationService. */
    static final class ClaimCalculationSink extends Sink {
        private final ClaimCalculationServiceGrpc.ClaimCalculationServiceBlockingStub stub;

        ClaimCalculationSink(ChannelRegistry channels) {
            this.stub = ClaimCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.ClaimCalculationService"));
        }

        @Override
        protected void perform(Snapshot snapshot) {
            stub.simulateClaim(SimulateClaimRequest.newBuilder()
                    .setClaimId(snapshot.status())
                    .setClaim(Claim.newBuilder().setClaimId(snapshot.message()).setSubject(snapshot.currencyCode()))
                    .build());
        }
    }

    /** Hands snapshots to acme.audit.v1.AuditTrailValidationService. */
    static final class AuditTrailValidationSink extends Sink {
        private final AuditTrailValidationServiceGrpc.AuditTrailValidationServiceBlockingStub stub;

        AuditTrailValidationSink(ChannelRegistry channels) {
            this.stub = AuditTrailValidationServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditTrailValidationService"));
        }

        @Override
        protected void perform(Snapshot snapshot) {
            stub.normalizeAuditTrail(NormalizeAuditTrailRequest.newBuilder()
                    .setReason(snapshot.correlationId())
                    .setAuditTrail(AuditTrail.newBuilder().setNotes(snapshot.status()))
                    .build());
        }
    }

    /** Hands snapshots to acme.ledger.v1.PostingBatchNotificationService. */
    static final class PostingBatchNotificationSink extends Sink {
        private final PostingBatchNotificationServiceGrpc.PostingBatchNotificationServiceBlockingStub stub;

        PostingBatchNotificationSink(ChannelRegistry channels) {
            this.stub = PostingBatchNotificationServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.PostingBatchNotificationService"));
        }

        @Override
        protected void perform(Snapshot snapshot) {
            stub.notifyPostingBatchWatchers(NotifyPostingBatchWatchersRequest.newBuilder()
                    .setDetails(NotifyPostingBatchWatchersRequest.Details.newBuilder().setChannel(snapshot.currencyCode()).setTemplateId(snapshot.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = TicketCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.helpdesk.v1.TicketCalculationService"));
        var response = reader.quoteTicket(QuoteTicketRequest.newBuilder().setReason("current-forward-ticket-message").build());
        Snapshot snapshot = new Snapshot(
                response.getResult().getMessage(),
                Text.normalize(response.getResult().getCorrelationId()),
                response.getBreakdown().getCurrencyCode(),
                response.getResult().getStatus());
        Sink sink = new ClaimCalculationSink(channels);
        sink.write(snapshot);
    }
}
