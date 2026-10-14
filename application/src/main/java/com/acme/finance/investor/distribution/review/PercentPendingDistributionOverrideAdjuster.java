package com.acme.finance.investor.distribution.review;

public record PercentPendingDistributionOverrideAdjuster(double percent) implements PendingDistributionOverrideStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingDistributionOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
