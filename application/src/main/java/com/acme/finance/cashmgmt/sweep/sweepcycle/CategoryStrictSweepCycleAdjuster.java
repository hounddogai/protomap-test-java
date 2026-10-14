package com.acme.finance.cashmgmt.sweep.sweepcycle;

import java.util.Map;

public record CategoryStrictSweepCycleAdjuster(Map<String, Double> factors) implements StrictSweepCycleStep {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(StrictSweepCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
