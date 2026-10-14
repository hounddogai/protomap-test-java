package com.acme.finance.spendctl.spendlimit.rule;

import java.util.Map;

public record LabelSpendLimitScheduleAdjuster(Map<String, Double> factors) implements SpendLimitScheduleFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(SpendLimitSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
