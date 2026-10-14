package com.acme.finance.leasing.remeasurement.allocation;

/** One step of the remeasurement claim calculation. */
public interface RemeasurementClaimStep {
    String describe();

    double adjust(RemeasurementClaim item, double value);
}
