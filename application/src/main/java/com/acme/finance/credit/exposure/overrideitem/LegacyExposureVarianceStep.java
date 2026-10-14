package com.acme.finance.credit.exposure.overrideitem;

/** One step of the legacy exposure variance calculation. */
public interface LegacyExposureVarianceStep {
    String describe();

    double adjust(LegacyExposureVariance item, double value);
}
