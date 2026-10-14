package com.acme.finance.leasing.renewal.exception;

/** One step of the lenient renewal profile calculation. */
public interface LenientRenewalProfileAdjuster {
    String describe();

    double adjust(LenientRenewalProfile item, double value);
}
