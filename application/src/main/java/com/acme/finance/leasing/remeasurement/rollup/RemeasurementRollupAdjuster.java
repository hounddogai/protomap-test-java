package com.acme.finance.leasing.remeasurement.rollup;

/** One step of the remeasurement rollup calculation. */
public interface RemeasurementRollupAdjuster {
    String describe();

    double adjust(RemeasurementRollup item, double value);
}
