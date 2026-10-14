package com.acme.finance.leasing.remeasurement.allocation;

/** One step of the remeasurement allocation calculation. */
public interface RemeasurementAllocationAdjuster {
    String describe();

    double adjust(RemeasurementAllocation item, double value);
}
