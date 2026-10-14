package com.acme.finance.revrec.performanceobligation.template;

import java.util.Map;

public record RegionPerformanceObligationOverrideAdjuster(
        Map<String, Double> factors) implements PerformanceObligationOverrideFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(PerformanceObligationOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
