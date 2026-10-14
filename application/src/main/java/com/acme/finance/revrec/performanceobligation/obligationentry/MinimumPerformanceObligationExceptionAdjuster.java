package com.acme.finance.revrec.performanceobligation.obligationentry;

public record MinimumPerformanceObligationExceptionAdjuster(
        double minimum) implements PerformanceObligationExceptionModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PerformanceObligationException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
