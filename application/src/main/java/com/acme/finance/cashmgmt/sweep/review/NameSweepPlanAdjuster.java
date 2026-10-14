package com.acme.finance.cashmgmt.sweep.review;

import java.util.Map;

public record NameSweepPlanAdjuster(Map<String, Double> factors) implements SweepPlanFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(SweepPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
