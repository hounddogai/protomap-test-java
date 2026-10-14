package com.acme.finance.investor.distribution.rollup;

public record CapDistributionProfileAdjuster(double cap) implements DistributionProfileStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DistributionProfile item, double value) {
        return Math.min(value, cap);
    }
}
