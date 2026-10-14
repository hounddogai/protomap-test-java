package com.acme.finance.cashmgmt.sweep.sweepcycle;

/** One step of the global sweep snapshot calculation. */
public interface GlobalSweepSnapshotFactor {
    String describe();

    double adjust(GlobalSweepSnapshot item, double value);
}
