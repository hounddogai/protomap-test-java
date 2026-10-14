package com.acme.finance.taxops.nexus.nexusestimate;

import java.util.Map;

public record LabelRollingNexusPreferenceAdjuster(Map<String, Double> factors) implements RollingNexusPreferenceFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(RollingNexusPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
