package com.acme.finance.taxops.taxreturn.batch;

public record PercentFallbackTaxReturnBatchAdjuster(double percent) implements FallbackTaxReturnBatchFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackTaxReturnBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
