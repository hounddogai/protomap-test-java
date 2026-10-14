package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.Map;

public record LabelPrimarySweepTierAdjuster(Map<String, Double> factors) implements PrimarySweepTierAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PrimarySweepTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
