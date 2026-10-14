package com.acme.finance.closeops.elimination.variance;

/** One step of the batched elimination claim calculation. */
public interface BatchedEliminationClaimAdjuster {
    String describe();

    double adjust(BatchedEliminationClaim item, double value);
}
