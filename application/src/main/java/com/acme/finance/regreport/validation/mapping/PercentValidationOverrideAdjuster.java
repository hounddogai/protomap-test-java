package com.acme.finance.regreport.validation.mapping;

public record PercentValidationOverrideAdjuster(double percent) implements ValidationOverrideStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ValidationOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
