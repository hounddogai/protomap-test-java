package com.acme.finance.cashmgmt.pool.rollup;

import java.util.Map;

public record TitlePoolPreferenceAdjuster(Map<String, Double> factors) implements PoolPreferenceStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PoolPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
