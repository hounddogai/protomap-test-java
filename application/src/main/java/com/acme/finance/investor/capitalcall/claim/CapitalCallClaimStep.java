package com.acme.finance.investor.capitalcall.claim;

/** One step of the capital call claim calculation. */
public interface CapitalCallClaimStep {
    String describe();

    double adjust(CapitalCallClaim item, double value);
}
