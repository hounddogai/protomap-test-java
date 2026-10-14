package com.acme.finance.cashmgmt.sweep.bundle;

public record SweepClaimCeilingOffsetAdjuster(double weight) implements SweepClaimAdjuster {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(SweepClaim item, double value) {
        return value + item.getCeiling() * weight;
    }
}
