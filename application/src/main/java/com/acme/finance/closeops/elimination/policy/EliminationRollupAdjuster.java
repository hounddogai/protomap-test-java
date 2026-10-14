package com.acme.finance.closeops.elimination.policy;

/** One step of the elimination rollup calculation. */
public interface EliminationRollupAdjuster {
    String describe();

    double adjust(EliminationRollup item, double value);
}
