package com.acme.finance.spendctl.spendlimit.preference;

public record MinimumSpendLimitPreferenceAdjuster(double minimum) implements SpendLimitPreferenceStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SpendLimitPreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
