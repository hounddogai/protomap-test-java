package com.acme.finance.ops.closeopsimporter;

import com.acme.customers.v1.MapPreferenceImportColumnsRequest;
import com.acme.customers.v1.PreferenceImportServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.QuoteUnderwritingRequest;
import com.acme.insurance.v1.UnderwritingCalculationServiceGrpc;
import com.acme.recruiting.v1.ExplainJobOpeningCalculationRequest;
import com.acme.recruiting.v1.JobOpening;
import com.acme.recruiting.v1.JobOpeningCalculationServiceGrpc;
import com.acme.risk.v1.ApproveRiskScenarioRequest;
import com.acme.risk.v1.RiskScenarioApprovalServiceGrpc;

/** Reads acme.insurance.v1.UnderwritingCalculationService/QuoteUnderwriting and hands what it keeps to the handoff of its kind. */
final class CopyUnderwritingId {
    private CopyUnderwritingId() {}

    /** What the job keeps of each QuoteUnderwriting response. */
    record Fields(String correlationId, String currencyCode, String subject, String message) {}

    /** Where the job hands each snapshot. */
    interface Handoff {
        void forward(Fields snapshot);
    }

    /** Hands snapshots to acme.customers.v1.PreferenceImportService. */
    static final class PreferenceImportHandoff implements Handoff {
        private final PreferenceImportServiceGrpc.PreferenceImportServiceBlockingStub stub;

        PreferenceImportHandoff(ChannelRegistry channels) {
            this.stub = PreferenceImportServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.PreferenceImportService"));
        }

        @Override
        public void forward(Fields snapshot) {
            stub.mapPreferenceImportColumns(MapPreferenceImportColumnsRequest.newBuilder()
                    .setPreferenceId(snapshot.correlationId())
                    .build());
        }
    }

    /** Sends snapshots to acme.recruiting.v1.JobOpeningCalculationService. */
    static final class JobOpeningCalculationHandoff implements Handoff {
        private final JobOpeningCalculationServiceGrpc.JobOpeningCalculationServiceBlockingStub stub;

        JobOpeningCalculationHandoff(ChannelRegistry channels) {
            this.stub = JobOpeningCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.recruiting.v1.JobOpeningCalculationService"));
        }

        @Override
        public void forward(Fields snapshot) {
            stub.explainJobOpeningCalculation(ExplainJobOpeningCalculationRequest.newBuilder()
                    .setJobOpeningId(snapshot.correlationId())
                    .setJobOpening(JobOpening.newBuilder().setNotes(snapshot.currencyCode()))
                    .build());
        }
    }

    /** Passes snapshots to acme.risk.v1.RiskScenarioApprovalService. */
    static final class RiskScenarioApprovalHandoff implements Handoff {
        private final RiskScenarioApprovalServiceGrpc.RiskScenarioApprovalServiceBlockingStub stub;

        RiskScenarioApprovalHandoff(ChannelRegistry channels) {
            this.stub = RiskScenarioApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.RiskScenarioApprovalService"));
        }

        @Override
        public void forward(Fields snapshot) {
            stub.approveRiskScenario(ApproveRiskScenarioRequest.newBuilder()
                    .setDetails(ApproveRiskScenarioRequest.Details.newBuilder().setApproverEmail(snapshot.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = UnderwritingCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.UnderwritingCalculationService"));
        var reply = reader.quoteUnderwriting(QuoteUnderwritingRequest.newBuilder().setUnderwritingId("primary-copy-underwriting-id").build());
        Fields snapshot = new Fields(
                reply.getResult().getCorrelationId(),
                reply.getBreakdown().getCurrencyCode(),
                Text.normalize(reply.getUnderwriting().getSubject()),
                Text.normalize(reply.getResult().getMessage()));
        dispatchCopyUnderwritingId("risk-scenario-approval", snapshot, channels);
    }

    /** Hands a snapshot to the handoff of its kind. */
    static void dispatchCopyUnderwritingId(String kind, Fields snapshot, ChannelRegistry channels) {
        Handoff handoff = null;
        switch (kind) {
            case "preference-import" -> handoff = new PreferenceImportHandoff(channels);
            case "job-opening-calculation" -> handoff = new JobOpeningCalculationHandoff(channels);
            case "risk-scenario-approval" -> handoff = new RiskScenarioApprovalHandoff(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        handoff.forward(snapshot);
    }
}
