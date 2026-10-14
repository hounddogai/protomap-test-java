package com.acme.finance.cashmgmt.pool.manifest;

import java.util.Map;

public record LabelPoolEstimateAdjuster(Map<String, Double> factors) implements PoolEstimateModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PoolEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
