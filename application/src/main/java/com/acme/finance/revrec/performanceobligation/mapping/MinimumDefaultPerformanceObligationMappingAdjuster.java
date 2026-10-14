package com.acme.finance.revrec.performanceobligation.mapping;

public record MinimumDefaultPerformanceObligationMappingAdjuster(
        double minimum) implements DefaultPerformanceObligationMappingModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultPerformanceObligationMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
