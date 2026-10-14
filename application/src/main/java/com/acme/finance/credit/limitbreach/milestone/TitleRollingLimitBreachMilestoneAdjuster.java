package com.acme.finance.credit.limitbreach.milestone;

import java.util.Map;

public record TitleRollingLimitBreachMilestoneAdjuster(
        Map<String, Double> factors) implements RollingLimitBreachMilestoneAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(RollingLimitBreachMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
