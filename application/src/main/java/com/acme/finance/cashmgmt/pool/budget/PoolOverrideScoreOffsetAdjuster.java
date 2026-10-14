package com.acme.finance.cashmgmt.pool.budget;

public record PoolOverrideScoreOffsetAdjuster(double weight) implements PoolOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(PoolOverride item, double value) {
        return value + item.getScore() * weight;
    }
}
