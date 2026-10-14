package com.acme.finance.revrec.performanceobligation.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPerformanceObligationMetricAdjuster(double step) implements PerformanceObligationMetricStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PerformanceObligationMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
