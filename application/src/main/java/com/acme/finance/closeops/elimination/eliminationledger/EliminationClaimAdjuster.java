package com.acme.finance.closeops.elimination.eliminationledger;

/** One step of the elimination claim calculation. */
public interface EliminationClaimAdjuster {
    String describe();

    double adjust(EliminationClaim item, double value);
}
