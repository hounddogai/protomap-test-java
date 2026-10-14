package com.acme.finance.revrec.performanceobligation.obligationentry;

public record MinimumFallbackPerformanceObligationEntryAdjuster(
        double minimum) implements FallbackPerformanceObligationEntryModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackPerformanceObligationEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
