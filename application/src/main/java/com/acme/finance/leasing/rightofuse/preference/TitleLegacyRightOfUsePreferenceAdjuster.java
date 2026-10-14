package com.acme.finance.leasing.rightofuse.preference;

import java.util.Map;

public record TitleLegacyRightOfUsePreferenceAdjuster(
        Map<String, Double> factors) implements LegacyRightOfUsePreferenceStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(LegacyRightOfUsePreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
