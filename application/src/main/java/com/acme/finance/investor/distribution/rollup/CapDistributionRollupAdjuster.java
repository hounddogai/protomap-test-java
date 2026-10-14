package com.acme.finance.investor.distribution.rollup;

public record CapDistributionRollupAdjuster(double cap) implements DistributionRollupFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DistributionRollup item, double value) {
        return Math.min(value, cap);
    }
}
