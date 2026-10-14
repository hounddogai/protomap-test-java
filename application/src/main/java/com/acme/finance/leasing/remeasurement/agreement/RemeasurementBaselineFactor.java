package com.acme.finance.leasing.remeasurement.agreement;

/** One step of the remeasurement baseline calculation. */
public interface RemeasurementBaselineFactor {
    String describe();

    double adjust(RemeasurementBaseline item, double value);
}
