package com.acme.finance.closeops.periodclose.closeallocation;

import java.util.Map;

public record LabelStrictPeriodCloseMilestoneAdjuster(
        Map<String, Double> factors) implements StrictPeriodCloseMilestoneFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(StrictPeriodCloseMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
