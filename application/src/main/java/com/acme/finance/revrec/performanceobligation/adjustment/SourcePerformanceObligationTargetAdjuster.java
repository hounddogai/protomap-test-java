package com.acme.finance.revrec.performanceobligation.adjustment;

import java.util.Map;

public record SourcePerformanceObligationTargetAdjuster(
        Map<String, Double> factors) implements PerformanceObligationTargetModifier {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(PerformanceObligationTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
