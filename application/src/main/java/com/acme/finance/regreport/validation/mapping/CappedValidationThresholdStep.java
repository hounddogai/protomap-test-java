package com.acme.finance.regreport.validation.mapping;

/** One step of the capped validation threshold calculation. */
public interface CappedValidationThresholdStep {
    String describe();

    double adjust(CappedValidationThreshold item, double value);
}
