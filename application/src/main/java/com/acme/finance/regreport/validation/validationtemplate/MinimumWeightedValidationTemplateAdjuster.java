package com.acme.finance.regreport.validation.validationtemplate;

public record MinimumWeightedValidationTemplateAdjuster(double minimum) implements WeightedValidationTemplateStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedValidationTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
