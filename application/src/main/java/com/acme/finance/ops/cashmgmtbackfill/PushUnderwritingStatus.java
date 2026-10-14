package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.compliance.v1.CheckSanctionEligibilityRequest;
import com.acme.compliance.v1.SanctionValidationServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.EstimateUnderwritingRequest;
import com.acme.insurance.v1.UnderwritingCalculationServiceGrpc;
import com.acme.treasury.v1.LiquidityForecast;
import com.acme.treasury.v1.LiquidityForecastCalculationServiceGrpc;
import com.acme.treasury.v1.RecalculateLiquidityForecastsRequest;
import java.util.Map;

/** Reads acme.insurance.v1.UnderwritingCalculationService/EstimateUnderwriting and hands what it keeps to the destination of its kind. */
final class PushUnderwritingStatus {
    private PushUnderwritingStatus() {}

    /** What the job keeps of each EstimateUnderwriting response. */
    record Row(String status, String subject) {}

    /** Where the job hands each snapshot. */
    interface Destination {
        void push(Row snapshot);
    }

    /** Passes snapshots to acme.treasury.v1.LiquidityForecastCalculationService. */
    static final class LiquidityForecastCalculationDestination implements Destination {
        private final LiquidityForecastCalculationServiceGrpc.LiquidityForecastCalculationServiceBlockingStub stub;

        LiquidityForecastCalculationDestination(ChannelRegistry channels) {
            this.stub = LiquidityForecastCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.LiquidityForecastCalculationService"));
        }

        @Override
        public void push(Row snapshot) {
            stub.recalculateLiquidityForecasts(RecalculateLiquidityForecastsRequest.newBuilder()
                    .setLiquidityForecast(LiquidityForecast.newBuilder().setNotes(snapshot.subject()))
                    .build());
        }
    }

    /** Passes snapshots to acme.compliance.v1.SanctionValidationService. */
    static final class SanctionValidationDestination implements Destination {
        private final SanctionValidationServiceGrpc.SanctionValidationServiceBlockingStub stub;

        SanctionValidationDestination(ChannelRegistry channels) {
            this.stub = SanctionValidationServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.SanctionValidationService"));
        }

        @Override
        public void push(Row snapshot) {
            stub.checkSanctionEligibility(CheckSanctionEligibilityRequest.newBuilder()
                    .setSanctionId(snapshot.subject())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = UnderwritingCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.UnderwritingCalculationService"));
        var found = upstream.estimateUnderwriting(EstimateUnderwritingRequest.newBuilder().setReason("main-push-underwriting-status").build());
        Row snapshot = new Row(found.getResult().getStatus(), found.getUnderwriting().getSubject());
        Map<String, Destination> registry = Map.of(
                "liquidity-forecast-calculation", new LiquidityForecastCalculationDestination(channels),
                "sanction-validation", new SanctionValidationDestination(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("liquidity-forecast-calculation")) {
                continue;
            }
            registry.get(kind).push(snapshot);
        }
    }
}
