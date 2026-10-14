package com.acme.finance.closeops.elimination.variance;

/** One step of the weighted elimination variance calculation. */
public interface WeightedEliminationVarianceStep {
    String describe();

    double adjust(WeightedEliminationVariance item, double value);
}
