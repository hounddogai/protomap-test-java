package com.acme.finance.regreport.validation.segment;

/** One step of the validation baseline calculation. */
public interface ValidationBaselineStep {
    String describe();

    double adjust(ValidationBaseline item, double value);
}
