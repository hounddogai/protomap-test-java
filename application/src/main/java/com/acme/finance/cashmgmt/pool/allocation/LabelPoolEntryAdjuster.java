package com.acme.finance.cashmgmt.pool.allocation;

import java.util.Map;

public record LabelPoolEntryAdjuster(Map<String, Double> factors) implements PoolEntryModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PoolEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
