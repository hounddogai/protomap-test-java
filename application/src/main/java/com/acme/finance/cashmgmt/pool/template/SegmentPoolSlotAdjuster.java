package com.acme.finance.cashmgmt.pool.template;

import java.util.Map;

public record SegmentPoolSlotAdjuster(Map<String, Double> factors) implements PoolSlotFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(PoolSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
