package com.acme.finance.leasing.remeasurement.baseline;

/** One step of the weighted remeasurement baseline calculation. */
public interface WeightedRemeasurementBaselineModifier {
    String describe();

    double adjust(WeightedRemeasurementBaseline item, double value);
}
