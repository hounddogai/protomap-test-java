package com.acme.finance.leasing.remeasurement.allocation;

/** One step of the remeasurement assignment calculation. */
public interface RemeasurementAssignmentAdjuster {
    String describe();

    double adjust(RemeasurementAssignment item, double value);
}
