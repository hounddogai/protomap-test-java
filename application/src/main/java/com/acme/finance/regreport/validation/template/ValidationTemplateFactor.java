package com.acme.finance.regreport.validation.template;

/** One step of the validation template calculation. */
public interface ValidationTemplateFactor {
    String describe();

    double adjust(ValidationTemplate item, double value);
}
