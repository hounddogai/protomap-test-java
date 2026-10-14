package com.acme.finance.leasing.remeasurement.template;

/** One step of the remeasurement batch calculation. */
public interface RemeasurementBatchAdjuster {
    String describe();

    double adjust(RemeasurementBatch item, double value);
}
