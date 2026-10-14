package com.acme.finance.cashmgmt.pool.metric;

public record PoolMetricCreatedAtOffsetAdjuster(double weight) implements PoolMetricModifier {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(PoolMetric item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
