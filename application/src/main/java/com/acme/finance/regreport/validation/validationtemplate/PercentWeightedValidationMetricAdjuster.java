package com.acme.finance.regreport.validation.validationtemplate;

public record PercentWeightedValidationMetricAdjuster(double percent) implements WeightedValidationMetricStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedValidationMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
