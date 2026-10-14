package com.acme.finance.credit.exposure.bundle;

/** One step of the scheduled exposure bundle calculation. */
public interface ScheduledExposureBundleAdjuster {
    String describe();

    double adjust(ScheduledExposureBundle item, double value);
}
