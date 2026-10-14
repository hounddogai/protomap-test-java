package com.acme.finance.fpna.driver.driveragreement;

/** One step of the lenient driver digest calculation. */
public interface LenientDriverDigestFactor {
    String describe();

    double adjust(LenientDriverDigest item, double value);
}
