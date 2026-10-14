package com.acme.finance.leasing.remeasurement.mapping;

/** One step of the fallback remeasurement digest calculation. */
public interface FallbackRemeasurementDigestModifier {
    String describe();

    double adjust(FallbackRemeasurementDigest item, double value);
}
