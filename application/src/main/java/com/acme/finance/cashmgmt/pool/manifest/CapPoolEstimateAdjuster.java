package com.acme.finance.cashmgmt.pool.manifest;

public record CapPoolEstimateAdjuster(double cap) implements PoolEstimateModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PoolEstimate item, double value) {
        return Math.min(value, cap);
    }
}
