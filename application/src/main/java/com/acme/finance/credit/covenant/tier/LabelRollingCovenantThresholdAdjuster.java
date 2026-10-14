package com.acme.finance.credit.covenant.tier;

import java.util.Map;

public record LabelRollingCovenantThresholdAdjuster(
        Map<String, Double> factors) implements RollingCovenantThresholdAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(RollingCovenantThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
