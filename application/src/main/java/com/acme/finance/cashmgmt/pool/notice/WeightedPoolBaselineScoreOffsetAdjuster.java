package com.acme.finance.cashmgmt.pool.notice;

public record WeightedPoolBaselineScoreOffsetAdjuster(double weight) implements WeightedPoolBaselineStep {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(WeightedPoolBaseline item, double value) {
        return value + item.getScore() * weight;
    }
}
