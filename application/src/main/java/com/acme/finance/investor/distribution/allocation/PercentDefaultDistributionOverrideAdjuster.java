package com.acme.finance.investor.distribution.allocation;

public record PercentDefaultDistributionOverrideAdjuster(double percent) implements DefaultDistributionOverrideStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultDistributionOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
