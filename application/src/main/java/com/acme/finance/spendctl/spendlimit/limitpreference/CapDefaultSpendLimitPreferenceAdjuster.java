package com.acme.finance.spendctl.spendlimit.limitpreference;

public record CapDefaultSpendLimitPreferenceAdjuster(double cap) implements DefaultSpendLimitPreferenceModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultSpendLimitPreference item, double value) {
        return Math.min(value, cap);
    }
}
