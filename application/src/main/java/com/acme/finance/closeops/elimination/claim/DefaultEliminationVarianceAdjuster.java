package com.acme.finance.closeops.elimination.claim;

/** One step of the default elimination variance calculation. */
public interface DefaultEliminationVarianceAdjuster {
    String describe();

    double adjust(DefaultEliminationVariance item, double value);
}
