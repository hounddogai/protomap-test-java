package com.acme.finance.investor.distribution.target;

public record PercentFallbackDistributionVarianceAdjuster(
        double percent) implements FallbackDistributionVarianceModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackDistributionVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
