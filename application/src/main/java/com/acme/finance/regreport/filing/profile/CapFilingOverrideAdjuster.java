package com.acme.finance.regreport.filing.profile;

public record CapFilingOverrideAdjuster(double cap) implements FilingOverrideStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingOverride item, double value) {
        return Math.min(value, cap);
    }
}
