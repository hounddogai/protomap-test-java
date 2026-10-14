package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictTaxReturnPreferenceAdjuster(double step) implements StrictTaxReturnPreferenceFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictTaxReturnPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
