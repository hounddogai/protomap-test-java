package com.acme.finance.regreport.validation.profile;

/** One step of the validation digest calculation. */
public interface ValidationDigestAdjuster {
    String describe();

    double adjust(ValidationDigest item, double value);
}
