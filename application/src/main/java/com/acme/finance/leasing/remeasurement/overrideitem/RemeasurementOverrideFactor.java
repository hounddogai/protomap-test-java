package com.acme.finance.leasing.remeasurement.overrideitem;

/** One step of the remeasurement override calculation. */
public interface RemeasurementOverrideFactor {
    String describe();

    double adjust(RemeasurementOverride item, double value);
}
