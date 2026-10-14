package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.Map;

public record LabelCappedPerformanceObligationTierAdjuster(
        Map<String, Double> factors) implements CappedPerformanceObligationTierModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(CappedPerformanceObligationTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
