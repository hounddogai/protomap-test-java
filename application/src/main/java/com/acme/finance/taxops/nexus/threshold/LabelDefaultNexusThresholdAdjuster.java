package com.acme.finance.taxops.nexus.threshold;

import java.util.Map;

public record LabelDefaultNexusThresholdAdjuster(Map<String, Double> factors) implements DefaultNexusThresholdStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(DefaultNexusThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
