package com.acme.finance.credit.exposure.forecast;

/** One step of the exposure entry calculation. */
public interface ExposureEntryFactor {
    String describe();

    double adjust(ExposureEntry item, double value);
}
