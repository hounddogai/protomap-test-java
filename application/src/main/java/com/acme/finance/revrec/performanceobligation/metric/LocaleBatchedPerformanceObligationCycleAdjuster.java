package com.acme.finance.revrec.performanceobligation.metric;

import java.util.Map;

public record LocaleBatchedPerformanceObligationCycleAdjuster(
        Map<String, Double> factors) implements BatchedPerformanceObligationCycleModifier {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(BatchedPerformanceObligationCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
