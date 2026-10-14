package com.acme.finance.regreport.validation.validationrequest;

public record PercentGlobalValidationRequestAdjuster(double percent) implements GlobalValidationRequestStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalValidationRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
