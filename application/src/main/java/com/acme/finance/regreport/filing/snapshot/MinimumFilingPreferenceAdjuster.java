package com.acme.finance.regreport.filing.snapshot;

public record MinimumFilingPreferenceAdjuster(double minimum) implements FilingPreferenceModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingPreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
