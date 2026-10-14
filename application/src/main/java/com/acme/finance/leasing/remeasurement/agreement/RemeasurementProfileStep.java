package com.acme.finance.leasing.remeasurement.agreement;

/** One step of the remeasurement profile calculation. */
public interface RemeasurementProfileStep {
    String describe();

    double adjust(RemeasurementProfile item, double value);
}
