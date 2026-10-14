package com.acme.finance.regreport.validation.mapping;

/** One step of the validation override calculation. */
public interface ValidationOverrideStep {
    String describe();

    double adjust(ValidationOverride item, double value);
}
