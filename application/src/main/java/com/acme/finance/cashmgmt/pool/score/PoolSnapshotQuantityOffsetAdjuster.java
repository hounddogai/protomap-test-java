package com.acme.finance.cashmgmt.pool.score;

public record PoolSnapshotQuantityOffsetAdjuster(double weight) implements PoolSnapshotModifier {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(PoolSnapshot item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
