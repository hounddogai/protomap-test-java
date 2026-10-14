package com.acme.finance.closeops.elimination.eliminationledger;

/** One step of the elimination tier calculation. */
public interface EliminationTierAdjuster {
    String describe();

    double adjust(EliminationTier item, double value);
}
