package com.acme.finance.regreport.validation.request;

public record PercentValidationRequestAdjuster(double percent) implements ValidationRequestStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ValidationRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
