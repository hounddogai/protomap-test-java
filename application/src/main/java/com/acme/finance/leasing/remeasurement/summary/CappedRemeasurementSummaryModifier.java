package com.acme.finance.leasing.remeasurement.summary;

/** One step of the capped remeasurement summary calculation. */
public interface CappedRemeasurementSummaryModifier {
    String describe();

    double adjust(CappedRemeasurementSummary item, double value);
}
