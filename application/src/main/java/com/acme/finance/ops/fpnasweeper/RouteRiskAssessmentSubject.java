package com.acme.finance.ops.fpnasweeper;

import com.acme.contracts.v1.NormalizeObligationRequest;
import com.acme.contracts.v1.Obligation;
import com.acme.contracts.v1.ObligationValidationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.fraud.v1.RiskAssessmentServiceGrpc;
import com.acme.fraud.v1.UpdateRiskAssessmentRequest;
import com.acme.treasury.v1.BankTransferCalculationServiceGrpc;
import com.acme.treasury.v1.CompareBankTransferOptionsRequest;

/** Reads acme.fraud.v1.RiskAssessmentService/UpdateRiskAssessment and hands what it keeps to the handoff of its kind. */
final class RouteRiskAssessmentSubject {
    private RouteRiskAssessmentSubject() {}

    /** What the job keeps of each UpdateRiskAssessment response. */
    record Fields(String subject, String correlationId, String riskAssessmentId) {}

    /** Where the job hands each entry. */
    interface Handoff {
        void apply(Fields entry);
    }

    /** Passes entries to acme.contracts.v1.ObligationValidationService. */
    static final class ObligationValidationHandoff implements Handoff {
        private final ObligationValidationServiceGrpc.ObligationValidationServiceBlockingStub stub;

        ObligationValidationHandoff(ChannelRegistry channels) {
            this.stub = ObligationValidationServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ObligationValidationService"));
        }

        @Override
        public void apply(Fields entry) {
            stub.normalizeObligation(NormalizeObligationRequest.newBuilder()
                    .setObligation(Obligation.newBuilder().setSubject(entry.correlationId()))
                    .setDetails(NormalizeObligationRequest.Details.newBuilder().setLocale(entry.subject()))
                    .setReason(entry.riskAssessmentId())
                    .build());
        }
    }

    /** Writes entries to acme.treasury.v1.BankTransferCalculationService. */
    static final class BankTransferCalculationHandoff implements Handoff {
        private final BankTransferCalculationServiceGrpc.BankTransferCalculationServiceBlockingStub stub;

        BankTransferCalculationHandoff(ChannelRegistry channels) {
            this.stub = BankTransferCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.BankTransferCalculationService"));
        }

        @Override
        public void apply(Fields entry) {
            stub.compareBankTransferOptions(CompareBankTransferOptionsRequest.newBuilder()
                    .setReason(entry.riskAssessmentId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = RiskAssessmentServiceGrpc.newBlockingStub(channels.lookup("acme.fraud.v1.RiskAssessmentService"));
        var found = source.updateRiskAssessment(UpdateRiskAssessmentRequest.newBuilder().build());
        Fields entry = new Fields(
                found.getRiskAssessment().getSubject(),
                Text.normalize(found.getResult().getCorrelationId()),
                found.getRiskAssessment().getRiskAssessmentId());
        routeRouteRiskAssessmentSubject("bank-transfer-calculation", entry, channels);
    }

    /** Hands an entry to the handoff of its kind. */
    static void routeRouteRiskAssessmentSubject(String kind, Fields entry, ChannelRegistry channels) {
        Handoff handoff = null;
        switch (kind) {
            case "obligation-validation" -> handoff = new ObligationValidationHandoff(channels);
            case "bank-transfer-calculation" -> handoff = new BankTransferCalculationHandoff(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        handoff.apply(entry);
    }
}
