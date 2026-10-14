package com.acme.finance.cashmgmt.pool.milestone;

public record PoolScoreTenorDaysOffsetAdjuster(double weight) implements PoolScoreStep {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(PoolScore item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
