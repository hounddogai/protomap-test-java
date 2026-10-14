package com.acme.finance.regreport.validation.validationrequest;

/** One step of the regional validation variance calculation. */
public interface RegionalValidationVarianceAdjuster {
    String describe();

    double adjust(RegionalValidationVariance item, double value);
}
