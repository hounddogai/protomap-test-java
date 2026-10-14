package com.acme.finance.revrec.performanceobligation.preference;

import java.util.Map;

public record CategoryPerformanceObligationPreferenceAdjuster(
        Map<String, Double> factors) implements PerformanceObligationPreferenceStep {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(PerformanceObligationPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
