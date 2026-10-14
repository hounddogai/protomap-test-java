package com.acme.finance.regreport.validation.validationtemplate;

public record PercentWeightedValidationPlanAdjuster(double percent) implements WeightedValidationPlanFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedValidationPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
