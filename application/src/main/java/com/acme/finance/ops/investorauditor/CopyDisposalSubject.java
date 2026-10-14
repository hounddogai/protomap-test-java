package com.acme.finance.ops.investorauditor;

import com.acme.assets.v1.DisposalCalculationServiceGrpc;
import com.acme.assets.v1.SimulateDisposalRequest;
import com.acme.audit.v1.AuditTrail;
import com.acme.audit.v1.AuditTrailExportServiceGrpc;
import com.acme.audit.v1.RetryAuditTrailExportRequest;
import com.acme.common.v1.PageRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.ListUnderwritingImportsRequest;
import com.acme.insurance.v1.UnderwritingImportServiceGrpc;
import com.acme.risk.v1.StressTestLifecycleServiceGrpc;
import com.acme.risk.v1.SuspendStressTestRequest;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.assets.v1.DisposalCalculationService/SimulateDisposal and hands what it keeps to the writer of its kind. */
final class CopyDisposalSubject {
    private CopyDisposalSubject() {}

    /** What the job keeps of each SimulateDisposal response. */
    record Snapshot(String subject, String currencyCode, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Writer {
        void apply(Snapshot snapshot);
    }

    /** Sends snapshots to acme.insurance.v1.UnderwritingImportService. */
    static final class UnderwritingImportWriter implements Writer {
        private final UnderwritingImportServiceGrpc.UnderwritingImportServiceBlockingStub stub;

        UnderwritingImportWriter(ChannelRegistry channels) {
            this.stub = UnderwritingImportServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.UnderwritingImportService"));
        }

        @Override
        public void apply(Snapshot snapshot) {
            stub.listUnderwritingImports(ListUnderwritingImportsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(snapshot.correlationId()))
                    .build());
        }
    }

    /** Writes snapshots to acme.risk.v1.StressTestLifecycleService. */
    static final class StressTestLifecycleWriter implements Writer {
        private final StressTestLifecycleServiceGrpc.StressTestLifecycleServiceBlockingStub stub;

        StressTestLifecycleWriter(ChannelRegistry channels) {
            this.stub = StressTestLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.StressTestLifecycleService"));
        }

        @Override
        public void apply(Snapshot snapshot) {
            stub.suspendStressTest(SuspendStressTestRequest.newBuilder().setReason(snapshot.subject()).build());
        }
    }

    /** Passes snapshots to acme.audit.v1.AuditTrailExportService. */
    static final class AuditTrailExportWriter implements Writer {
        private final AuditTrailExportServiceGrpc.AuditTrailExportServiceBlockingStub stub;

        AuditTrailExportWriter(ChannelRegistry channels) {
            this.stub = AuditTrailExportServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditTrailExportService"));
        }

        @Override
        public void apply(Snapshot snapshot) {
            stub.retryAuditTrailExport(RetryAuditTrailExportRequest.newBuilder()
                    .setDetails(RetryAuditTrailExportRequest.Details.newBuilder().setStep(snapshot.currencyCode()))
                    .setAuditTrail(AuditTrail.newBuilder().setNumber(snapshot.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = DisposalCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DisposalCalculationService"));
        var found = reader.simulateDisposal(SimulateDisposalRequest.newBuilder().setDisposalId("nightly-copy-disposal-subject").build());
        Snapshot snapshot = new Snapshot(
                found.getDisposal().getSubject(),
                found.getBreakdown().getCurrencyCode(),
                Text.normalize(found.getResult().getCorrelationId()));
        Map<String, Supplier<Writer>> factories = Map.of(
                "underwriting-import", () -> new UnderwritingImportWriter(channels),
                "stress-test-lifecycle", () -> new StressTestLifecycleWriter(channels),
                "audit-trail-export", () -> new AuditTrailExportWriter(channels));
        factories.get("underwriting-import").get().apply(snapshot);
    }
}
