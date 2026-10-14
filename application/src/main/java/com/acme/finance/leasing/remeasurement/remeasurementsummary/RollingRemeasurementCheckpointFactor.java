package com.acme.finance.leasing.remeasurement.remeasurementsummary;

/** One step of the rolling remeasurement checkpoint calculation. */
public interface RollingRemeasurementCheckpointFactor {
    String describe();

    double adjust(RollingRemeasurementCheckpoint item, double value);
}
