package com.acme.finance.spendctl.spendlimit.preference;

import java.util.Map;

public record CategorySpendLimitPreferenceAdjuster(Map<String, Double> factors) implements SpendLimitPreferenceStep {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(SpendLimitPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
