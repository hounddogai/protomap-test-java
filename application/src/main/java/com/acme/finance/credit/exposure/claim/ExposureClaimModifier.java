package com.acme.finance.credit.exposure.claim;

/** One step of the exposure claim calculation. */
public interface ExposureClaimModifier {
    String describe();

    double adjust(ExposureClaim item, double value);
}
