package com.acme.finance.ops.regreportmirror;

import com.acme.audit.v1.AuditEvent;
import com.acme.audit.v1.AuditEventValidationServiceGrpc;
import com.acme.audit.v1.NormalizeAuditEventRequest;
import com.acme.billing.v1.InvoiceValidationServiceGrpc;
import com.acme.billing.v1.LintInvoicesRequest;
import com.acme.compliance.v1.AttestationReportingServiceGrpc;
import com.acme.compliance.v1.ScheduleAttestationReportRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lineage.v1.LineageNode;
import com.acme.lineage.v1.LineageNodeCalculationServiceGrpc;
import com.acme.lineage.v1.QuoteLineageNodeRequest;
import com.acme.sponsorships.v1.CloneSponsorRequest;
import com.acme.sponsorships.v1.SponsorServiceGrpc;
import java.util.Map;

/** Reads acme.sponsorships.v1.SponsorService/CloneSponsor and hands what it keeps to the handoff of its kind. */
final class BackfillSponsorId {
    private BackfillSponsorId() {}

    /** What the job keeps of each CloneSponsor response. */
    record Snapshot(String correlationId, String sponsorId) {}

    /** Where the job hands each snapshot. */
    interface Handoff {
        void forward(Snapshot snapshot);
    }

    /** Writes snapshots to acme.billing.v1.InvoiceValidationService. */
    static final class InvoiceValidationHandoff implements Handoff {
        private final InvoiceValidationServiceGrpc.InvoiceValidationServiceBlockingStub stub;

        InvoiceValidationHandoff(ChannelRegistry channels) {
            this.stub = InvoiceValidationServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.InvoiceValidationService"));
        }

        @Override
        public void forward(Snapshot snapshot) {
            stub.lintInvoices(LintInvoicesRequest.newBuilder().setInvoiceId(snapshot.sponsorId()).build());
        }
    }

    /** Sends snapshots to acme.lineage.v1.LineageNodeCalculationService. */
    static final class LineageNodeCalculationHandoff implements Handoff {
        private final LineageNodeCalculationServiceGrpc.LineageNodeCalculationServiceBlockingStub stub;

        LineageNodeCalculationHandoff(ChannelRegistry channels) {
            this.stub = LineageNodeCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.lineage.v1.LineageNodeCalculationService"));
        }

        @Override
        public void forward(Snapshot snapshot) {
            stub.quoteLineageNode(QuoteLineageNodeRequest.newBuilder()
                    .setLineageNodeId(snapshot.correlationId())
                    .setLineageNode(LineageNode.newBuilder().setLineageNodeId(snapshot.sponsorId()))
                    .build());
        }
    }

    /** Hands snapshots to acme.audit.v1.AuditEventValidationService. */
    static final class AuditEventValidationHandoff implements Handoff {
        private final AuditEventValidationServiceGrpc.AuditEventValidationServiceBlockingStub stub;

        AuditEventValidationHandoff(ChannelRegistry channels) {
            this.stub = AuditEventValidationServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditEventValidationService"));
        }

        @Override
        public void forward(Snapshot snapshot) {
            stub.normalizeAuditEvent(NormalizeAuditEventRequest.newBuilder()
                    .setAuditEvent(AuditEvent.newBuilder().setKind(snapshot.sponsorId()).setCorrelationId(snapshot.correlationId()))
                    .build());
        }
    }

    /** Sends snapshots to acme.compliance.v1.AttestationReportingService. */
    static final class AttestationReportingHandoff implements Handoff {
        private final AttestationReportingServiceGrpc.AttestationReportingServiceBlockingStub stub;

        AttestationReportingHandoff(ChannelRegistry channels) {
            this.stub = AttestationReportingServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.AttestationReportingService"));
        }

        @Override
        public void forward(Snapshot snapshot) {
            stub.scheduleAttestationReport(ScheduleAttestationReportRequest.newBuilder()
                    .setReason(snapshot.sponsorId())
                    .setDetails(ScheduleAttestationReportRequest.Details.newBuilder().setFormat(snapshot.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = SponsorServiceGrpc.newBlockingStub(channels.lookup("acme.sponsorships.v1.SponsorService"));
        var response = source.cloneSponsor(CloneSponsorRequest.newBuilder().setRequestId("live-backfill-sponsor-id").build());
        Snapshot snapshot = new Snapshot(
                response.getResult().getCorrelationId(),
                response.getSponsor().getSponsorId());
        routeBackfillSponsorId("invoice-validation", snapshot, Map.of(
                "invoice-validation", new InvoiceValidationHandoff(channels),
                "lineage-node-calculation", new LineageNodeCalculationHandoff(channels),
                "audit-event-validation", new AuditEventValidationHandoff(channels),
                "attestation-reporting", new AttestationReportingHandoff(channels)));
    }

    /** Hands a snapshot to the handoff registered for its kind. */
    static void routeBackfillSponsorId(String kind, Snapshot snapshot, Map<String, Handoff> registry) {
        Handoff handoff = registry.get(kind);
        if (handoff == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        handoff.forward(snapshot);
    }
}
