package com.acme.finance.leasing.lease.plan;

public record LeaseMetricScoreOffsetAdjuster(double weight) implements LeaseMetricStep {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(LeaseMetric item, double value) {
        return value + item.getScore() * weight;
    }
}
