package com.acme.finance.credit.covenant.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCovenantPreferenceAdjuster(double step) implements CovenantPreferenceStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CovenantPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
