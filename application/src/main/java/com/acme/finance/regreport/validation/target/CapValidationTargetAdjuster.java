package com.acme.finance.regreport.validation.target;

public record CapValidationTargetAdjuster(double cap) implements ValidationTargetModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ValidationTarget item, double value) {
        return Math.min(value, cap);
    }
}
