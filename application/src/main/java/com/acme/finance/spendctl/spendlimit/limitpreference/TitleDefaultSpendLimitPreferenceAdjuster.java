package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.Map;

public record TitleDefaultSpendLimitPreferenceAdjuster(
        Map<String, Double> factors) implements DefaultSpendLimitPreferenceModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(DefaultSpendLimitPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
