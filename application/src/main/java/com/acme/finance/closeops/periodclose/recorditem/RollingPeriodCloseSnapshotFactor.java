package com.acme.finance.closeops.periodclose.recorditem;

/** One step of the rolling period close snapshot calculation. */
public interface RollingPeriodCloseSnapshotFactor {
    String describe();

    double adjust(RollingPeriodCloseSnapshot item, double value);
}
