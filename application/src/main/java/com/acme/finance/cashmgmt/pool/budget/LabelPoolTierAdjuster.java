package com.acme.finance.cashmgmt.pool.budget;

import java.util.Map;

public record LabelPoolTierAdjuster(Map<String, Double> factors) implements PoolTierFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PoolTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
