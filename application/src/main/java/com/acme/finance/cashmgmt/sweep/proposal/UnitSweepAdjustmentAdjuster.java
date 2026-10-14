package com.acme.finance.cashmgmt.sweep.proposal;

import java.util.Map;

public record UnitSweepAdjustmentAdjuster(Map<String, Double> factors) implements SweepAdjustmentAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(SweepAdjustment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
