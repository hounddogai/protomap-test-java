package com.acme.finance.leasing.remeasurement.metric;

/** One step of the remeasurement request calculation. */
public interface RemeasurementRequestStep {
    String describe();

    double adjust(RemeasurementRequest item, double value);
}
