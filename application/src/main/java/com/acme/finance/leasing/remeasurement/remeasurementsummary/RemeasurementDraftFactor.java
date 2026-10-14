package com.acme.finance.leasing.remeasurement.remeasurementsummary;

/** One step of the remeasurement draft calculation. */
public interface RemeasurementDraftFactor {
    String describe();

    double adjust(RemeasurementDraft item, double value);
}
