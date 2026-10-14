package com.acme.finance.revrec.performanceobligation.obligationentry;

import java.util.Map;

public record RegionFallbackPerformanceObligationEntryAdjuster(
        Map<String, Double> factors) implements FallbackPerformanceObligationEntryModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(FallbackPerformanceObligationEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
