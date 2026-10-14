package com.acme.finance.regreport.validation.validationtemplate;

public record CapWeightedValidationMetricAdjuster(double cap) implements WeightedValidationMetricStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedValidationMetric item, double value) {
        return Math.min(value, cap);
    }
}
