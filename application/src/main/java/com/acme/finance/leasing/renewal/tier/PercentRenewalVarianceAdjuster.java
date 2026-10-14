package com.acme.finance.leasing.renewal.tier;

public record PercentRenewalVarianceAdjuster(double percent) implements RenewalVarianceFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RenewalVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
