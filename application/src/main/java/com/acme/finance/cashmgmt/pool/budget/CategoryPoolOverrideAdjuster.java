package com.acme.finance.cashmgmt.pool.budget;

import java.util.Map;

public record CategoryPoolOverrideAdjuster(Map<String, Double> factors) implements PoolOverrideAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(PoolOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
