package com.acme.finance.revrec.schedule.item;

import java.util.Map;

public record LabelTieredScheduleMilestoneAdjuster(
        Map<String, Double> factors) implements TieredScheduleMilestoneAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(TieredScheduleMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
