package com.acme.finance.cashmgmt.pool.segment;

import java.util.Map;

public record NamePoolSegmentAdjuster(Map<String, Double> factors) implements PoolSegmentStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PoolSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
