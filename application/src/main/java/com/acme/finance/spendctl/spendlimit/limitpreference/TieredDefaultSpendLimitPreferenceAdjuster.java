package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.List;

public record TieredDefaultSpendLimitPreferenceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DefaultSpendLimitPreferenceModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DefaultSpendLimitPreference item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
