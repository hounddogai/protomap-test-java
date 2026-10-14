package com.acme.finance.taxops.taxreturn.preference;

public record PercentStrictTaxReturnPreferenceAdjuster(double percent) implements StrictTaxReturnPreferenceFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictTaxReturnPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
