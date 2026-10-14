package com.acme.finance.cashmgmt.pool.target;

public record PoolTargetThresholdOffsetAdjuster(double weight) implements PoolTargetAdjuster {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(PoolTarget item, double value) {
        return value + item.getThreshold() * weight;
    }
}
