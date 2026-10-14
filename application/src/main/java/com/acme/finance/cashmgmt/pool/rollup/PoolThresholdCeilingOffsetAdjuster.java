package com.acme.finance.cashmgmt.pool.rollup;

public record PoolThresholdCeilingOffsetAdjuster(double weight) implements PoolThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(PoolThreshold item, double value) {
        return value + item.getCeiling() * weight;
    }
}
