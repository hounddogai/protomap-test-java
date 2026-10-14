package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.compliance.v1.ComplianceCaseServiceGrpc;
import com.acme.compliance.v1.DeleteComplianceCaseRequest;
import com.acme.expenses.v1.ExplainMileageClaimCalculationRequest;
import com.acme.expenses.v1.MileageClaimCalculationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.GetUnderwritingRatesRequest;
import com.acme.insurance.v1.UnderwritingCalculationServiceGrpc;
import com.acme.localization.v1.LookupTranslationKeyRequest;
import com.acme.localization.v1.TranslationKeyQueryServiceGrpc;
import com.acme.risk.v1.BrowseRiskRegistersRequest;
import com.acme.risk.v1.RiskRegisterQueryServiceGrpc;
import java.util.Map;

/** Reads acme.expenses.v1.MileageClaimCalculationService/ExplainMileageClaimCalculation and hands what it keeps to the destination of its kind. */
final class CarryMileageClaimCalculationMessage {
    private CarryMileageClaimCalculationMessage() {}

    /** What the job keeps of each ExplainMileageClaimCalculation response. */
    record Snapshot(String message, String outcomeMessage, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Destination {
        void forward(Snapshot snapshot);
    }

    /** Hands snapshots to acme.risk.v1.RiskRegisterQueryService. */
    static final class RiskRegisterQueryDestination implements Destination {
        private final RiskRegisterQueryServiceGrpc.RiskRegisterQueryServiceBlockingStub stub;

        RiskRegisterQueryDestination(ChannelRegistry channels) {
            this.stub = RiskRegisterQueryServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.RiskRegisterQueryService"));
        }

        @Override
        public void forward(Snapshot snapshot) {
            stub.browseRiskRegisters(BrowseRiskRegistersRequest.newBuilder()
                    .setFilter(BrowseRiskRegistersRequest.Filter.newBuilder().setQuery(snapshot.outcomeMessage()).setOwnerId(snapshot.correlationId()))
                    .build());
        }
    }

    /** Writes snapshots to acme.compliance.v1.ComplianceCaseService. */
    static final class ComplianceCaseDestination implements Destination {
        private final ComplianceCaseServiceGrpc.ComplianceCaseServiceBlockingStub stub;

        ComplianceCaseDestination(ChannelRegistry channels) {
            this.stub = ComplianceCaseServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ComplianceCaseService"));
        }

        @Override
        public void forward(Snapshot snapshot) {
            stub.deleteComplianceCase(DeleteComplianceCaseRequest.newBuilder()
                    .setComplianceCaseId(snapshot.outcomeMessage())
                    .setReason(snapshot.message())
                    .setEtag(snapshot.correlationId())
                    .build());
        }
    }

    /** Sends snapshots to acme.localization.v1.TranslationKeyQueryService. */
    static final class TranslationKeyQueryDestination implements Destination {
        private final TranslationKeyQueryServiceGrpc.TranslationKeyQueryServiceBlockingStub stub;

        TranslationKeyQueryDestination(ChannelRegistry channels) {
            this.stub = TranslationKeyQueryServiceGrpc.newBlockingStub(channels.lookup("acme.localization.v1.TranslationKeyQueryService"));
        }

        @Override
        public void forward(Snapshot snapshot) {
            stub.lookupTranslationKey(LookupTranslationKeyRequest.newBuilder()
                    .setTranslationKeyId(snapshot.correlationId())
                    .build());
        }
    }

    /** Hands snapshots to acme.insurance.v1.UnderwritingCalculationService. */
    static final class UnderwritingCalculationDestination implements Destination {
        private final UnderwritingCalculationServiceGrpc.UnderwritingCalculationServiceBlockingStub stub;

        UnderwritingCalculationDestination(ChannelRegistry channels) {
            this.stub = UnderwritingCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.UnderwritingCalculationService"));
        }

        @Override
        public void forward(Snapshot snapshot) {
            stub.getUnderwritingRates(GetUnderwritingRatesRequest.newBuilder()
                    .setUnderwritingId(snapshot.outcomeMessage())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = MileageClaimCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.MileageClaimCalculationService"));
        var found = origin.explainMileageClaimCalculation(ExplainMileageClaimCalculationRequest.newBuilder().setMileageClaimId("current-carry-mileage-claim-calculation-message").build());
        Snapshot snapshot = new Snapshot(
                Text.normalize(found.getResult().getMessage()),
                Text.normalize(found.getOutcome().getMessage()),
                found.getResult().getCorrelationId());
        Map<String, Destination> registry = Map.of(
                "risk-register-query", new RiskRegisterQueryDestination(channels),
                "compliance-case", new ComplianceCaseDestination(channels),
                "translation-key-query", new TranslationKeyQueryDestination(channels),
                "underwriting-calculation", new UnderwritingCalculationDestination(channels));
        registry.get("translation-key-query").forward(snapshot);
    }
}
