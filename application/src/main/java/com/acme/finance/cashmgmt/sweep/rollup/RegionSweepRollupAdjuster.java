package com.acme.finance.cashmgmt.sweep.rollup;

import java.util.Map;

public record RegionSweepRollupAdjuster(Map<String, Double> factors) implements SweepRollupFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(SweepRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
