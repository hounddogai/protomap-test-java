package com.acme.finance.taxops.taxreturn.preference;

public record PercentTaxReturnPreferenceAdjuster(double percent) implements TaxReturnPreferenceFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxReturnPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
