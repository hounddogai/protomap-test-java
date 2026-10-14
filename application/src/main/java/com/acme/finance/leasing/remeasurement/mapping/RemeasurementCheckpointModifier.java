package com.acme.finance.leasing.remeasurement.mapping;

/** One step of the remeasurement checkpoint calculation. */
public interface RemeasurementCheckpointModifier {
    String describe();

    double adjust(RemeasurementCheckpoint item, double value);
}
