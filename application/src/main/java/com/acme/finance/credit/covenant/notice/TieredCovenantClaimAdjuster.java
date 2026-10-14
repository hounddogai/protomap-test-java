package com.acme.finance.credit.covenant.notice;

/** One step of the tiered covenant claim calculation. */
public interface TieredCovenantClaimAdjuster {
    String describe();

    double adjust(TieredCovenantClaim item, double value);
}
