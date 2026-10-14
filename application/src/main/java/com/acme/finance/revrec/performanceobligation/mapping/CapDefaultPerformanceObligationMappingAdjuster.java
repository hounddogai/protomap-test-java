package com.acme.finance.revrec.performanceobligation.mapping;

public record CapDefaultPerformanceObligationMappingAdjuster(
        double cap) implements DefaultPerformanceObligationMappingModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultPerformanceObligationMapping item, double value) {
        return Math.min(value, cap);
    }
}
