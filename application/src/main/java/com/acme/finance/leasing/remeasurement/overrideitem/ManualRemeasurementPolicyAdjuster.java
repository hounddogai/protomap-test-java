package com.acme.finance.leasing.remeasurement.overrideitem;

/** One step of the manual remeasurement policy calculation. */
public interface ManualRemeasurementPolicyAdjuster {
    String describe();

    double adjust(ManualRemeasurementPolicy item, double value);
}
