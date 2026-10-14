package com.acme.finance.leasing.remeasurement.overrideitem;

/** One step of the remeasurement target calculation. */
public interface RemeasurementTargetFactor {
    String describe();

    double adjust(RemeasurementTarget item, double value);
}
