package com.acme.finance.spendctl.spendlimit.limitpreference;

public record MinimumDefaultSpendLimitPreferenceAdjuster(
        double minimum) implements DefaultSpendLimitPreferenceModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultSpendLimitPreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
