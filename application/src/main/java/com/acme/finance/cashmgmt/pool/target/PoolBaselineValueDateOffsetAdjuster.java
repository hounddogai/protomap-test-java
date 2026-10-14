package com.acme.finance.cashmgmt.pool.target;

public record PoolBaselineValueDateOffsetAdjuster(double weight) implements PoolBaselineModifier {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(PoolBaseline item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
