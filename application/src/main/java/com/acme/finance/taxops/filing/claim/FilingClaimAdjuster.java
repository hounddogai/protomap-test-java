package com.acme.finance.taxops.filing.claim;

/** One step of the filing claim calculation. */
public interface FilingClaimAdjuster {
    String describe();

    double adjust(FilingClaim item, double value);
}
