package com.acme.finance.regreport.validation.validationrequest;

/** One step of the global validation request calculation. */
public interface GlobalValidationRequestStep {
    String describe();

    double adjust(GlobalValidationRequest item, double value);
}
