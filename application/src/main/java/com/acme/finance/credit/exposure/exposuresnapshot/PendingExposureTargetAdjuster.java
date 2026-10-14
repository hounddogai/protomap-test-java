package com.acme.finance.credit.exposure.exposuresnapshot;

/** One step of the pending exposure target calculation. */
public interface PendingExposureTargetAdjuster {
    String describe();

    double adjust(PendingExposureTarget item, double value);
}
