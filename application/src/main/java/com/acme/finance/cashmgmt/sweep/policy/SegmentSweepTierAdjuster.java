package com.acme.finance.cashmgmt.sweep.policy;

import java.util.Map;

public record SegmentSweepTierAdjuster(Map<String, Double> factors) implements SweepTierAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(SweepTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
