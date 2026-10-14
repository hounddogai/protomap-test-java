package com.acme.finance.revrec.performanceobligation.metric;

public record CapPerformanceObligationMetricAdjuster(double cap) implements PerformanceObligationMetricStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PerformanceObligationMetric item, double value) {
        return Math.min(value, cap);
    }
}
