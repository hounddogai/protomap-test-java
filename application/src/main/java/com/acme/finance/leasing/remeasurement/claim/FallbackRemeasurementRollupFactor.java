package com.acme.finance.leasing.remeasurement.claim;

/** One step of the fallback remeasurement rollup calculation. */
public interface FallbackRemeasurementRollupFactor {
    String describe();

    double adjust(FallbackRemeasurementRollup item, double value);
}
