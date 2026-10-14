package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

public record MinimumFallbackPerformanceObligationGroupAdjuster(
        double minimum) implements FallbackPerformanceObligationGroupModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackPerformanceObligationGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
