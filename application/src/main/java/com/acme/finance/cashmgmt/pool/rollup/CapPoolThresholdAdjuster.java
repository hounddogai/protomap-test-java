package com.acme.finance.cashmgmt.pool.rollup;

public record CapPoolThresholdAdjuster(double cap) implements PoolThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PoolThreshold item, double value) {
        return Math.min(value, cap);
    }
}
