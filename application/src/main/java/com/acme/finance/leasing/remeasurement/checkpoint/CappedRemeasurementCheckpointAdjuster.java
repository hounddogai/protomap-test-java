package com.acme.finance.leasing.remeasurement.checkpoint;

/** One step of the capped remeasurement checkpoint calculation. */
public interface CappedRemeasurementCheckpointAdjuster {
    String describe();

    double adjust(CappedRemeasurementCheckpoint item, double value);
}
