package com.acme.finance.investor.distribution.rollup;

public record CapDistributionTargetAdjuster(double cap) implements DistributionTargetStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DistributionTarget item, double value) {
        return Math.min(value, cap);
    }
}
