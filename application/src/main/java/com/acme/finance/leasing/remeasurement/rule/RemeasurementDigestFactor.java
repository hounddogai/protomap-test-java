package com.acme.finance.leasing.remeasurement.rule;

/** One step of the remeasurement digest calculation. */
public interface RemeasurementDigestFactor {
    String describe();

    double adjust(RemeasurementDigest item, double value);
}
