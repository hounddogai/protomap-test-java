package com.acme.finance.revrec.performanceobligation.preference;

import java.util.List;

public record TieredPerformanceObligationPreferenceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PerformanceObligationPreferenceStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PerformanceObligationPreference item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
