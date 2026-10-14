package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.Map;

public record NameTieredSweepCycleAdjuster(Map<String, Double> factors) implements TieredSweepCycleModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(TieredSweepCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
