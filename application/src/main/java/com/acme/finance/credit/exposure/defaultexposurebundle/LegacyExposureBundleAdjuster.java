package com.acme.finance.credit.exposure.defaultexposurebundle;

/** One step of the legacy exposure bundle calculation. */
public interface LegacyExposureBundleAdjuster {
    String describe();

    double adjust(LegacyExposureBundle item, double value);
}
