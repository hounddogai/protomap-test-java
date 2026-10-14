package com.acme.finance.cashmgmt.sweep.rollup;

/** One step of the sweep rollup calculation. */
public interface SweepRollupFactor {
    String describe();

    double adjust(SweepRollup item, double value);
}
