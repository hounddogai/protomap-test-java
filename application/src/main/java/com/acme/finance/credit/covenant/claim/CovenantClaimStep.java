package com.acme.finance.credit.covenant.claim;

/** One step of the covenant claim calculation. */
public interface CovenantClaimStep {
    String describe();

    double adjust(CovenantClaim item, double value);
}
