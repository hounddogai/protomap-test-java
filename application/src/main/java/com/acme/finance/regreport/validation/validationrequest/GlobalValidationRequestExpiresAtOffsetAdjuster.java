package com.acme.finance.regreport.validation.validationrequest;

public record GlobalValidationRequestExpiresAtOffsetAdjuster(double weight) implements GlobalValidationRequestStep {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(GlobalValidationRequest item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
