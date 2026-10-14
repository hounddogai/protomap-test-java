package com.acme.finance.closeops.elimination.claim;

/** One step of the capped elimination claim calculation. */
public interface CappedEliminationClaimAdjuster {
    String describe();

    double adjust(CappedEliminationClaim item, double value);
}
