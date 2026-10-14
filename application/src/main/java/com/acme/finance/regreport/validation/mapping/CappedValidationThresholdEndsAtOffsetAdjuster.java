package com.acme.finance.regreport.validation.mapping;

public record CappedValidationThresholdEndsAtOffsetAdjuster(double weight) implements CappedValidationThresholdStep {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(CappedValidationThreshold item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
