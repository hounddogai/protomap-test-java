package com.acme.finance.revrec.performanceobligation.window;

public record MinimumPerformanceObligationThresholdAdjuster(
        double minimum) implements PerformanceObligationThresholdStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PerformanceObligationThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
