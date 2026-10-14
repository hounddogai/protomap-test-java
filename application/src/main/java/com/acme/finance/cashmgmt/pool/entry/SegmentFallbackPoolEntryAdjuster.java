package com.acme.finance.cashmgmt.pool.entry;

import java.util.Map;

public record SegmentFallbackPoolEntryAdjuster(Map<String, Double> factors) implements FallbackPoolEntryStep {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(FallbackPoolEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
