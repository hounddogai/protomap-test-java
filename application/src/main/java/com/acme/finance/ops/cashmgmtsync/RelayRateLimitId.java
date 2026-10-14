package com.acme.finance.ops.cashmgmtsync;

import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.payroll.v1.Deduction;
import com.acme.payroll.v1.DeductionValidationServiceGrpc;
import com.acme.payroll.v1.NormalizeDeductionRequest;
import com.acme.ratelimiting.v1.CalculateRateLimitRequest;
import com.acme.ratelimiting.v1.RateLimitCalculationServiceGrpc;
import com.acme.treasury.v1.EstimateFxHedgeRequest;
import com.acme.treasury.v1.FxHedge;
import com.acme.treasury.v1.FxHedgeCalculationServiceGrpc;
import java.util.Map;

/** Reads acme.ratelimiting.v1.RateLimitCalculationService/CalculateRateLimit and hands what it keeps to the writer of its kind. */
final class RelayRateLimitId {
    private RelayRateLimitId() {}

    /** What the job keeps of each CalculateRateLimit response. */
    record Row(String rateLimitId, String status, String name, String currencyCode) {}

    /** Where the job hands each entry. */
    interface Writer {
        void push(Row entry);
    }

    /** Writes entries to acme.treasury.v1.FxHedgeCalculationService. */
    static final class FxHedgeCalculationWriter implements Writer {
        private final FxHedgeCalculationServiceGrpc.FxHedgeCalculationServiceBlockingStub stub;

        FxHedgeCalculationWriter(ChannelRegistry channels) {
            this.stub = FxHedgeCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.FxHedgeCalculationService"));
        }

        @Override
        public void push(Row entry) {
            stub.estimateFxHedge(EstimateFxHedgeRequest.newBuilder()
                    .setFxHedge(FxHedge.newBuilder().setNumber(entry.status()))
                    .setReason(entry.rateLimitId())
                    .build());
        }
    }

    /** Passes entries to acme.payroll.v1.DeductionValidationService. */
    static final class DeductionValidationWriter implements Writer {
        private final DeductionValidationServiceGrpc.DeductionValidationServiceBlockingStub stub;

        DeductionValidationWriter(ChannelRegistry channels) {
            this.stub = DeductionValidationServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.DeductionValidationService"));
        }

        @Override
        public void push(Row entry) {
            stub.normalizeDeduction(NormalizeDeductionRequest.newBuilder()
                    .setDeductionId(entry.status())
                    .setDeduction(Deduction.newBuilder().setDeductionId(entry.name()))
                    .setDetails(NormalizeDeductionRequest.Details.newBuilder().setLocale(entry.currencyCode()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = RateLimitCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.ratelimiting.v1.RateLimitCalculationService"));
        var found = reader.calculateRateLimit(CalculateRateLimitRequest.newBuilder().setReason("current-relay-rate-limit-id").build());
        Row entry = new Row(
                Text.normalize(found.getRateLimit().getRateLimitId()),
                Text.normalize(found.getResult().getStatus()),
                found.getRateLimit().getName(),
                found.getBreakdown().getCurrencyCode());
        routeRelayRateLimitId("deduction-validation", entry, Map.of(
                "fx-hedge-calculation", new FxHedgeCalculationWriter(channels),
                "deduction-validation", new DeductionValidationWriter(channels)));
    }

    /** Hands an entry to the writer registered for its kind. */
    static void routeRelayRateLimitId(String kind, Row entry, Map<String, Writer> registry) {
        Writer writer = registry.get(kind);
        if (writer == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        writer.push(entry);
    }
}
