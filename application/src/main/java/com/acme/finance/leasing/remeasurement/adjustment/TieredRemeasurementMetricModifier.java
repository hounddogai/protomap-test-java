package com.acme.finance.leasing.remeasurement.adjustment;

/** One step of the tiered remeasurement metric calculation. */
public interface TieredRemeasurementMetricModifier {
    String describe();

    double adjust(TieredRemeasurementMetric item, double value);
}
