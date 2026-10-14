package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.Map;

public record UnitFallbackPerformanceObligationGroupAdjuster(
        Map<String, Double> factors) implements FallbackPerformanceObligationGroupModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(FallbackPerformanceObligationGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
