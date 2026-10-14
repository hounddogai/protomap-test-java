package com.acme.finance.regreport.validation.rollup;

/** One step of the validation threshold calculation. */
public interface ValidationThresholdModifier {
    String describe();

    double adjust(ValidationThreshold item, double value);
}
