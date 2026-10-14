package com.acme.finance.closeops.elimination.estimate;

/** One step of the elimination estimate calculation. */
public interface EliminationEstimateStep {
    String describe();

    double adjust(EliminationEstimate item, double value);
}
