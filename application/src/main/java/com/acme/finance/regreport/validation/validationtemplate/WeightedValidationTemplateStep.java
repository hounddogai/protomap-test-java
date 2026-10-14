package com.acme.finance.regreport.validation.validationtemplate;

/** One step of the weighted validation template calculation. */
public interface WeightedValidationTemplateStep {
    String describe();

    double adjust(WeightedValidationTemplate item, double value);
}
