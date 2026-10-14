package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxReturnPreferenceAdjuster(double step) implements TaxReturnPreferenceFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxReturnPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
