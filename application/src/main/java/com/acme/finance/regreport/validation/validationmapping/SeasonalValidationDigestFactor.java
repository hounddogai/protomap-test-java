package com.acme.finance.regreport.validation.validationmapping;

/** One step of the seasonal validation digest calculation. */
public interface SeasonalValidationDigestFactor {
    String describe();

    double adjust(SeasonalValidationDigest item, double value);
}
