package com.acme.finance.credit.limitbreach.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientLimitBreachPreferenceAdjuster(
        double step) implements LenientLimitBreachPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientLimitBreachPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
