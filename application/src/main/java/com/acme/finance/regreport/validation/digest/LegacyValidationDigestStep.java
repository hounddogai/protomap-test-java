package com.acme.finance.regreport.validation.digest;

/** One step of the legacy validation digest calculation. */
public interface LegacyValidationDigestStep {
    String describe();

    double adjust(LegacyValidationDigest item, double value);
}
