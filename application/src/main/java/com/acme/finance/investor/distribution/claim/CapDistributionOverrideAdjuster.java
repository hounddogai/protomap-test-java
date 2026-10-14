package com.acme.finance.investor.distribution.claim;

public record CapDistributionOverrideAdjuster(double cap) implements DistributionOverrideStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DistributionOverride item, double value) {
        return Math.min(value, cap);
    }
}
