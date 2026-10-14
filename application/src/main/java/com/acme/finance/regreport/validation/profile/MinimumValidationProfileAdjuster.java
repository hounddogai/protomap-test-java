package com.acme.finance.regreport.validation.profile;

public record MinimumValidationProfileAdjuster(double minimum) implements ValidationProfileModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ValidationProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
