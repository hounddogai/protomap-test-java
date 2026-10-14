package com.acme.finance.closeops.periodclose.estimate;

import java.util.Map;

public record RegionPeriodCloseBundleAdjuster(Map<String, Double> factors) implements PeriodCloseBundleModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(PeriodCloseBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
