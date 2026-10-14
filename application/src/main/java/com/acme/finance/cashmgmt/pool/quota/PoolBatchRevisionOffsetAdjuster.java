package com.acme.finance.cashmgmt.pool.quota;

public record PoolBatchRevisionOffsetAdjuster(double weight) implements PoolBatchAdjuster {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(PoolBatch item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
