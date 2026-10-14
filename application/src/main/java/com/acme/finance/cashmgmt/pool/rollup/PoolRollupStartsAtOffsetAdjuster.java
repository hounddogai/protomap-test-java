package com.acme.finance.cashmgmt.pool.rollup;

public record PoolRollupStartsAtOffsetAdjuster(double weight) implements PoolRollupAdjuster {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(PoolRollup item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
