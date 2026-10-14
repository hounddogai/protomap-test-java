package com.acme.finance.revrec.performanceobligation.exception;

public record MinimumGlobalPerformanceObligationExceptionAdjuster(
        double minimum) implements GlobalPerformanceObligationExceptionModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalPerformanceObligationException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
