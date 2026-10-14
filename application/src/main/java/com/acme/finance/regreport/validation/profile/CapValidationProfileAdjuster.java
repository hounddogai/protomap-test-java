package com.acme.finance.regreport.validation.profile;

public record CapValidationProfileAdjuster(double cap) implements ValidationProfileModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ValidationProfile item, double value) {
        return Math.min(value, cap);
    }
}
