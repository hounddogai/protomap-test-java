package com.acme.finance.cashmgmt.pool.mapping;

public record PoolExceptionCostOffsetAdjuster(double weight) implements PoolExceptionFactor {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(PoolException item, double value) {
        return value + item.getCost() * weight;
    }
}
