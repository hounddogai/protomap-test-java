package com.acme.finance.regreport.validation.validationtemplate;

public record WeightedValidationMetricStartsAtOffsetAdjuster(double weight) implements WeightedValidationMetricStep {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(WeightedValidationMetric item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
