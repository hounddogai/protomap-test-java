package com.acme.finance.regreport.validation.manifest;

/** One step of the validation claim calculation. */
public interface ValidationClaimFactor {
    String describe();

    double adjust(ValidationClaim item, double value);
}
