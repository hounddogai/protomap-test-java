package com.acme.finance.spendctl.spendlimit.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSpendLimitPreferenceAdjuster(double step) implements SpendLimitPreferenceStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SpendLimitPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
