package com.acme.finance.investor.distribution.adjustment;

public record CapDistributionBundleAdjuster(double cap) implements DistributionBundleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DistributionBundle item, double value) {
        return Math.min(value, cap);
    }
}
