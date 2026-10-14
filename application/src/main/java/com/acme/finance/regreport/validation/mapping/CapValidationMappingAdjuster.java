package com.acme.finance.regreport.validation.mapping;

public record CapValidationMappingAdjuster(double cap) implements ValidationMappingAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ValidationMapping item, double value) {
        return Math.min(value, cap);
    }
}
