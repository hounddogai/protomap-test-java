package com.acme.finance.revrec.performanceobligation.exception;

import java.util.List;

public record TieredGlobalPerformanceObligationExceptionAdjuster(
        List<Double> bounds,
        List<Double> rates) implements GlobalPerformanceObligationExceptionModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(GlobalPerformanceObligationException item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
