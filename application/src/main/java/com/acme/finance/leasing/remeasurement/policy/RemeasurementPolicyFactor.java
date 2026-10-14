package com.acme.finance.leasing.remeasurement.policy;

/** One step of the remeasurement policy calculation. */
public interface RemeasurementPolicyFactor {
    String describe();

    double adjust(RemeasurementPolicy item, double value);
}
