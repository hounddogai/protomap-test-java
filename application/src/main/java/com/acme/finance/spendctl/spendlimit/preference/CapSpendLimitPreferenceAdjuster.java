package com.acme.finance.spendctl.spendlimit.preference;

public record CapSpendLimitPreferenceAdjuster(double cap) implements SpendLimitPreferenceStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SpendLimitPreference item, double value) {
        return Math.min(value, cap);
    }
}
