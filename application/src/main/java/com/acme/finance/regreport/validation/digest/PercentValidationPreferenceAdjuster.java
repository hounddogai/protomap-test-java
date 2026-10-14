package com.acme.finance.regreport.validation.digest;

public record PercentValidationPreferenceAdjuster(double percent) implements ValidationPreferenceStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ValidationPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
