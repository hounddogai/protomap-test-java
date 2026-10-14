package com.acme.finance.cashmgmt.pool.metric;

import java.util.Map;

public record UnitLenientPoolThresholdAdjuster(Map<String, Double> factors) implements LenientPoolThresholdModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(LenientPoolThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
