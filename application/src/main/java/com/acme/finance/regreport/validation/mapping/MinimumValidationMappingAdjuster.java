package com.acme.finance.regreport.validation.mapping;

public record MinimumValidationMappingAdjuster(double minimum) implements ValidationMappingAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ValidationMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
