package com.acme.finance.cashmgmt.sweep.cycle;

/** One step of the sweep snapshot calculation. */
public interface SweepSnapshotFactor {
    String describe();

    double adjust(SweepSnapshot item, double value);
}
