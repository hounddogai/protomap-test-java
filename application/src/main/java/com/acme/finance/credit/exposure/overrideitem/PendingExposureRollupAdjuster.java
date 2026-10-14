package com.acme.finance.credit.exposure.overrideitem;

/** One step of the pending exposure rollup calculation. */
public interface PendingExposureRollupAdjuster {
    String describe();

    double adjust(PendingExposureRollup item, double value);
}
