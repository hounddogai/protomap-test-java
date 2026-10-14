package com.acme.finance.revrec.performanceobligation.segment;

import java.util.Map;

public record UnitPerformanceObligationTierAdjuster(
        Map<String, Double> factors) implements PerformanceObligationTierAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(PerformanceObligationTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
