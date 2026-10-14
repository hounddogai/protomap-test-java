package com.acme.finance.closeops.elimination.draft;

/** One step of the batched elimination variance calculation. */
public interface BatchedEliminationVarianceStep {
    String describe();

    double adjust(BatchedEliminationVariance item, double value);
}
