package com.acme.finance.investor.fund.preference;

import java.util.Map;

public record LabelFallbackFundPreferenceAdjuster(Map<String, Double> factors) implements FallbackFundPreferenceFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(FallbackFundPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
