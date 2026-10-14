package com.acme.finance.revrec.performanceobligation.template;

public record MinimumPerformanceObligationOverrideAdjuster(
        double minimum) implements PerformanceObligationOverrideFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PerformanceObligationOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
