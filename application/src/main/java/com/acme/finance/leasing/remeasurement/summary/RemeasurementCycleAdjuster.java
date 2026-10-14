package com.acme.finance.leasing.remeasurement.summary;

/** One step of the remeasurement cycle calculation. */
public interface RemeasurementCycleAdjuster {
    String describe();

    double adjust(RemeasurementCycle item, double value);
}
