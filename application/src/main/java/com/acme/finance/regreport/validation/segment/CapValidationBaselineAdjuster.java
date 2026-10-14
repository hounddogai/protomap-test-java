package com.acme.finance.regreport.validation.segment;

public record CapValidationBaselineAdjuster(double cap) implements ValidationBaselineStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ValidationBaseline item, double value) {
        return Math.min(value, cap);
    }
}
