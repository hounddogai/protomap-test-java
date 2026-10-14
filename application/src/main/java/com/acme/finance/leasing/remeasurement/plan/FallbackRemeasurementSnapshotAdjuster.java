package com.acme.finance.leasing.remeasurement.plan;

/** One step of the fallback remeasurement snapshot calculation. */
public interface FallbackRemeasurementSnapshotAdjuster {
    String describe();

    double adjust(FallbackRemeasurementSnapshot item, double value);
}
