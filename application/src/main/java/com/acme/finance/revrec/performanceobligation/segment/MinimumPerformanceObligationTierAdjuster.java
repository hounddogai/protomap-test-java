package com.acme.finance.revrec.performanceobligation.segment;

public record MinimumPerformanceObligationTierAdjuster(double minimum) implements PerformanceObligationTierAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PerformanceObligationTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
