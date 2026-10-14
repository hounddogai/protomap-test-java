package com.acme.finance.revrec.performanceobligation.allocation;

import java.util.Map;

public record LabelRollingPerformanceObligationThresholdAdjuster(
        Map<String, Double> factors) implements RollingPerformanceObligationThresholdModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(RollingPerformanceObligationThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
