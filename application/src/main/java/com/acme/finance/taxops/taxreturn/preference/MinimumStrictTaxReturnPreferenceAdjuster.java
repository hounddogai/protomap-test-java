package com.acme.finance.taxops.taxreturn.preference;

public record MinimumStrictTaxReturnPreferenceAdjuster(double minimum) implements StrictTaxReturnPreferenceFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictTaxReturnPreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
