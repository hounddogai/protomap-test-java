package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.Map;

public record NamePerformanceObligationPolicyAdjuster(
        Map<String, Double> factors) implements PerformanceObligationPolicyStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PerformanceObligationPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
