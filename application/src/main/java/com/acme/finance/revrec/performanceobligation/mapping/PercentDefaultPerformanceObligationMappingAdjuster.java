package com.acme.finance.revrec.performanceobligation.mapping;

public record PercentDefaultPerformanceObligationMappingAdjuster(
        double percent) implements DefaultPerformanceObligationMappingModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultPerformanceObligationMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
