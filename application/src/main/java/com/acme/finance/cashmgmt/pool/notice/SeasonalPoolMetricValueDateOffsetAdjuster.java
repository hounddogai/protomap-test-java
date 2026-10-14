package com.acme.finance.cashmgmt.pool.notice;

public record SeasonalPoolMetricValueDateOffsetAdjuster(double weight) implements SeasonalPoolMetricAdjuster {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(SeasonalPoolMetric item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
