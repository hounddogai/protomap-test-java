package com.acme.finance.cashmgmt.sweep.profile;

import java.util.Map;

public record LabelSweepProfileAdjuster(Map<String, Double> factors) implements SweepProfileAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(SweepProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
