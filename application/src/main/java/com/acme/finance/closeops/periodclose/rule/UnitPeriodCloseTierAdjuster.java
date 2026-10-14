package com.acme.finance.closeops.periodclose.rule;

import java.util.Map;

public record UnitPeriodCloseTierAdjuster(Map<String, Double> factors) implements PeriodCloseTierFactor {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(PeriodCloseTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
