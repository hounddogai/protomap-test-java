package com.acme.finance.credit.exposure.entry;

/** One step of the adaptive exposure entry calculation. */
public interface AdaptiveExposureEntryAdjuster {
    String describe();

    double adjust(AdaptiveExposureEntry item, double value);
}
