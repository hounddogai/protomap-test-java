package com.acme.finance.taxops.taxreturn.preference;

public record CapStrictTaxReturnPreferenceAdjuster(double cap) implements StrictTaxReturnPreferenceFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictTaxReturnPreference item, double value) {
        return Math.min(value, cap);
    }
}
