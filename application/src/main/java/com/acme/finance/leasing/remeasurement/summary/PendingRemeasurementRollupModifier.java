package com.acme.finance.leasing.remeasurement.summary;

/** One step of the pending remeasurement rollup calculation. */
public interface PendingRemeasurementRollupModifier {
    String describe();

    double adjust(PendingRemeasurementRollup item, double value);
}
