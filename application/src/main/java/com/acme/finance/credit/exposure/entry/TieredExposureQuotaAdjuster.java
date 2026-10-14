package com.acme.finance.credit.exposure.entry;

/** One step of the tiered exposure quota calculation. */
public interface TieredExposureQuotaAdjuster {
    String describe();

    double adjust(TieredExposureQuota item, double value);
}
