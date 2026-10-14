package com.acme.finance.regreport.filing.snapshot;

public record CapFilingPreferenceAdjuster(double cap) implements FilingPreferenceModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingPreference item, double value) {
        return Math.min(value, cap);
    }
}
