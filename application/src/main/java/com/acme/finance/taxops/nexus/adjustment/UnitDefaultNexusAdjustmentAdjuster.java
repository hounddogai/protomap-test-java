package com.acme.finance.taxops.nexus.adjustment;

import java.util.Map;

public record UnitDefaultNexusAdjustmentAdjuster(Map<String, Double> factors) implements DefaultNexusAdjustmentFactor {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(DefaultNexusAdjustment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
