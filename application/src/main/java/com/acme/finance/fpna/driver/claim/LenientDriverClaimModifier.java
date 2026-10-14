package com.acme.finance.fpna.driver.claim;

/** One step of the lenient driver claim calculation. */
public interface LenientDriverClaimModifier {
    String describe();

    double adjust(LenientDriverClaim item, double value);
}
