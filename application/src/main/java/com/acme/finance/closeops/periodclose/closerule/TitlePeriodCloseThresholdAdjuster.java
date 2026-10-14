package com.acme.finance.closeops.periodclose.closerule;

import java.util.Map;

public record TitlePeriodCloseThresholdAdjuster(Map<String, Double> factors) implements PeriodCloseThresholdModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PeriodCloseThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
