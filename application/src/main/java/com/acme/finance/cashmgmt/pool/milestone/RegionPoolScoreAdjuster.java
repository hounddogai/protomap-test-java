package com.acme.finance.cashmgmt.pool.milestone;

import java.util.Map;

public record RegionPoolScoreAdjuster(Map<String, Double> factors) implements PoolScoreStep {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(PoolScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
