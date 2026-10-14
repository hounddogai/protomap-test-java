package com.acme.finance.leasing.renewal.tier;

public record PercentRenewalBatchAdjuster(double percent) implements RenewalBatchFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RenewalBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
