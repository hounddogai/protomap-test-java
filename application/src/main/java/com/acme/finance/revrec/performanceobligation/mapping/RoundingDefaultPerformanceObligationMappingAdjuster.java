package com.acme.finance.revrec.performanceobligation.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultPerformanceObligationMappingAdjuster(
        double step) implements DefaultPerformanceObligationMappingModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultPerformanceObligationMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
