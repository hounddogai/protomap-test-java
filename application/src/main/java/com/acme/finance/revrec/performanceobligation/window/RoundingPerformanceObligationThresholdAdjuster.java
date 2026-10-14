package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPerformanceObligationThresholdAdjuster(
        double step) implements PerformanceObligationThresholdStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PerformanceObligationThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
