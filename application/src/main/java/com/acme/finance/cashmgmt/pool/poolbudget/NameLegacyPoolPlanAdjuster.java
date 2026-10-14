package com.acme.finance.cashmgmt.pool.poolbudget;

import java.util.Map;

public record NameLegacyPoolPlanAdjuster(Map<String, Double> factors) implements LegacyPoolPlanAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(LegacyPoolPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
