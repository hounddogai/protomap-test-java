package com.acme.finance.leasing.remeasurement.policy;

/** One step of the remeasurement summary calculation. */
public interface RemeasurementSummaryFactor {
    String describe();

    double adjust(RemeasurementSummary item, double value);
}
