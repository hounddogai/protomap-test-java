package com.acme.finance.closeops.periodclose.budget;

import java.util.Map;

public record NamePeriodCloseScoreAdjuster(Map<String, Double> factors) implements PeriodCloseScoreAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PeriodCloseScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
