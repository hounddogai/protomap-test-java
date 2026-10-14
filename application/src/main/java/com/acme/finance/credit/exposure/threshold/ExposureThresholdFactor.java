package com.acme.finance.credit.exposure.threshold;

/** One step of the exposure threshold calculation. */
public interface ExposureThresholdFactor {
    String describe();

    double adjust(ExposureThreshold item, double value);
}
