package com.acme.finance.cashmgmt.pool.quota;

import java.util.Map;

public record LabelPoolBatchAdjuster(Map<String, Double> factors) implements PoolBatchAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PoolBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
