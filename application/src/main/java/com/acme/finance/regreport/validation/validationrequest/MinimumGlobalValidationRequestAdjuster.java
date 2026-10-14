package com.acme.finance.regreport.validation.validationrequest;

public record MinimumGlobalValidationRequestAdjuster(double minimum) implements GlobalValidationRequestStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalValidationRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
