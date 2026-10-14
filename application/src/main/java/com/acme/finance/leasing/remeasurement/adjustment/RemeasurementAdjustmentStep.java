package com.acme.finance.leasing.remeasurement.adjustment;

/** One step of the remeasurement adjustment calculation. */
public interface RemeasurementAdjustmentStep {
    String describe();

    double adjust(RemeasurementAdjustment item, double value);
}
