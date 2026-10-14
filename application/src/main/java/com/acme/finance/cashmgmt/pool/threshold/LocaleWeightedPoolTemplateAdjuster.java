package com.acme.finance.cashmgmt.pool.threshold;

import java.util.Map;

public record LocaleWeightedPoolTemplateAdjuster(Map<String, Double> factors) implements WeightedPoolTemplateAdjuster {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(WeightedPoolTemplate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
