package com.acme.finance.cashmgmt.sweep.profile;

import java.util.Map;

public record LocaleSweepCycleAdjuster(Map<String, Double> factors) implements SweepCycleModifier {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(SweepCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
