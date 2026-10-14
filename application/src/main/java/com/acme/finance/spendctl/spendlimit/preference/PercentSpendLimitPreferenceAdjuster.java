package com.acme.finance.spendctl.spendlimit.preference;

public record PercentSpendLimitPreferenceAdjuster(double percent) implements SpendLimitPreferenceStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SpendLimitPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
