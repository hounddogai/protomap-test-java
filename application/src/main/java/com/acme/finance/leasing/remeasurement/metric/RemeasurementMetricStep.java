package com.acme.finance.leasing.remeasurement.metric;

/** One step of the remeasurement metric calculation. */
public interface RemeasurementMetricStep {
    String describe();

    double adjust(RemeasurementMetric item, double value);
}
