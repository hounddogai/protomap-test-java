package com.acme.finance.regreport.validation.rollup;

/** One step of the regional validation target calculation. */
public interface RegionalValidationTargetStep {
    String describe();

    double adjust(RegionalValidationTarget item, double value);
}
