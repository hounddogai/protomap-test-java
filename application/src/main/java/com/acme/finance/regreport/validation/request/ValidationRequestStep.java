package com.acme.finance.regreport.validation.request;

/** One step of the validation request calculation. */
public interface ValidationRequestStep {
    String describe();

    double adjust(ValidationRequest item, double value);
}
