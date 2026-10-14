package com.acme.finance.closeops.elimination.eliminationcycle;

/** One step of the rolling elimination rollup calculation. */
public interface RollingEliminationRollupAdjuster {
    String describe();

    double adjust(RollingEliminationRollup item, double value);
}
