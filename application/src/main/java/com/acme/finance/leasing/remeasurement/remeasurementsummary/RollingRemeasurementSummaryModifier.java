package com.acme.finance.leasing.remeasurement.remeasurementsummary;

/** One step of the rolling remeasurement summary calculation. */
public interface RollingRemeasurementSummaryModifier {
    String describe();

    double adjust(RollingRemeasurementSummary item, double value);
}
