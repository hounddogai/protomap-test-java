package com.acme.finance.revrec.performanceobligation.metric;

public record PerformanceObligationMetricExposureOffsetAdjuster(
        double weight) implements PerformanceObligationMetricStep {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(PerformanceObligationMetric item, double value) {
        return value + item.getExposure() * weight;
    }
}
