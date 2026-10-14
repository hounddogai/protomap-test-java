package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.Map;

public record UnitStrictPerformanceObligationPlanAdjuster(
        Map<String, Double> factors) implements StrictPerformanceObligationPlanAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(StrictPerformanceObligationPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
