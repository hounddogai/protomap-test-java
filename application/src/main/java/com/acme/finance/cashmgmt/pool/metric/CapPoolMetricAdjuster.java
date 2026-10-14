package com.acme.finance.cashmgmt.pool.metric;

public record CapPoolMetricAdjuster(double cap) implements PoolMetricModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PoolMetric item, double value) {
        return Math.min(value, cap);
    }
}
