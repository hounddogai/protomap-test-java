package com.acme.finance.investor.distribution.target;

public record CapFallbackDistributionVarianceAdjuster(double cap) implements FallbackDistributionVarianceModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackDistributionVariance item, double value) {
        return Math.min(value, cap);
    }
}
