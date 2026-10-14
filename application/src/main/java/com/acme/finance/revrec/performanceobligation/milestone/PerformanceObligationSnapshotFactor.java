package com.acme.finance.revrec.performanceobligation.milestone;

/** One step of the performance obligation snapshot calculation. */
public interface PerformanceObligationSnapshotFactor {
    String describe();

    double adjust(PerformanceObligationSnapshot item, double value);
}
