package com.acme.finance.cashmgmt.pool.manifest;

import java.util.Map;

public record LabelGlobalPoolMilestoneAdjuster(Map<String, Double> factors) implements GlobalPoolMilestoneAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(GlobalPoolMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
