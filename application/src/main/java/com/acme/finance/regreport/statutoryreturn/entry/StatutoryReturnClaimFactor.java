package com.acme.finance.regreport.statutoryreturn.entry;

/** One step of the statutory return claim calculation. */
public interface StatutoryReturnClaimFactor {
    String describe();

    double adjust(StatutoryReturnClaim item, double value);
}
