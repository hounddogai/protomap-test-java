package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultSpendLimitPreferenceAdjuster(double step) implements DefaultSpendLimitPreferenceModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultSpendLimitPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
