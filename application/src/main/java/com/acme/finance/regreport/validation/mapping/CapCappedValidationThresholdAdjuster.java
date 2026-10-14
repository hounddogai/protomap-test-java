package com.acme.finance.regreport.validation.mapping;

public record CapCappedValidationThresholdAdjuster(double cap) implements CappedValidationThresholdStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedValidationThreshold item, double value) {
        return Math.min(value, cap);
    }
}
