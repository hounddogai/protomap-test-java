package com.acme.finance.cashmgmt.sweep.checkpoint;

/** One step of the sweep checkpoint calculation. */
public interface SweepCheckpointFactor {
    String describe();

    double adjust(SweepCheckpoint item, double value);
}
