package com.acme.finance.leasing.renewal.claim;

/** One step of the renewal claim calculation. */
public interface RenewalClaimStep {
    String describe();

    double adjust(RenewalClaim item, double value);
}
