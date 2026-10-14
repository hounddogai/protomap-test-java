package com.acme.finance.investor.distribution.adjustment;

public record PercentDistributionBundleAdjuster(double percent) implements DistributionBundleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DistributionBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
