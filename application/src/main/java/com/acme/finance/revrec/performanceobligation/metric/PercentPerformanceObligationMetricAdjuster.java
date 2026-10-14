package com.acme.finance.revrec.performanceobligation.metric;

public record PercentPerformanceObligationMetricAdjuster(double percent) implements PerformanceObligationMetricStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PerformanceObligationMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
