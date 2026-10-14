package com.acme.finance.investor.distribution.adjustment;

public record CapDistributionTierAdjuster(double cap) implements DistributionTierStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DistributionTier item, double value) {
        return Math.min(value, cap);
    }
}
