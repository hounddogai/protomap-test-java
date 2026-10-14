package com.acme.finance.regreport.validation.request;

public record MinimumValidationRequestAdjuster(double minimum) implements ValidationRequestStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ValidationRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
