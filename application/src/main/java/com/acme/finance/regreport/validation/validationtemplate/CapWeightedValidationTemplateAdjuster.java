package com.acme.finance.regreport.validation.validationtemplate;

public record CapWeightedValidationTemplateAdjuster(double cap) implements WeightedValidationTemplateStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedValidationTemplate item, double value) {
        return Math.min(value, cap);
    }
}
