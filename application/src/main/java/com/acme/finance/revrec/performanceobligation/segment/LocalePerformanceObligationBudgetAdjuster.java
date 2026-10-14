package com.acme.finance.revrec.performanceobligation.segment;

import java.util.Map;

public record LocalePerformanceObligationBudgetAdjuster(
        Map<String, Double> factors) implements PerformanceObligationBudgetStep {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(PerformanceObligationBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
