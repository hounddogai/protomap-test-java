package com.acme.finance.cashmgmt.pool.target;

import java.util.Map;

public record LabelPoolTargetAdjuster(Map<String, Double> factors) implements PoolTargetAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PoolTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
