package com.acme.finance.cashmgmt.sweep.manifest;

import java.util.Map;

public record LabelScheduledSweepPolicyAdjuster(Map<String, Double> factors) implements ScheduledSweepPolicyFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ScheduledSweepPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
