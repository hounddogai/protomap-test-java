package com.acme.finance.revrec.performanceobligation.milestone;

public record MinimumGlobalPerformanceObligationWindowAdjuster(
        double minimum) implements GlobalPerformanceObligationWindowModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalPerformanceObligationWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
