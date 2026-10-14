package com.acme.finance.revrec.performanceobligation.obligationcycle;

public record MinimumCappedPerformanceObligationTierAdjuster(
        double minimum) implements CappedPerformanceObligationTierModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedPerformanceObligationTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
