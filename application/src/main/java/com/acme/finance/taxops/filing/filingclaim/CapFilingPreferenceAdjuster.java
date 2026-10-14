package com.acme.finance.taxops.filing.filingclaim;

public record CapFilingPreferenceAdjuster(double cap) implements FilingPreferenceStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingPreference item, double value) {
        return Math.min(value, cap);
    }
}
