package com.acme.finance.investor.distribution.allocation;

public record PercentRollingDistributionVarianceAdjuster(
        double percent) implements RollingDistributionVarianceModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingDistributionVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
