package com.acme.finance.regreport.validation.validationmapping;

public record CapScheduledValidationMappingAdjuster(double cap) implements ScheduledValidationMappingModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledValidationMapping item, double value) {
        return Math.min(value, cap);
    }
}
