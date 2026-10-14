package com.acme.finance.regreport.validation.digest;

public record CapValidationPreferenceAdjuster(double cap) implements ValidationPreferenceStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ValidationPreference item, double value) {
        return Math.min(value, cap);
    }
}
