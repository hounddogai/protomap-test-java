package com.acme.finance.credit.exposure.exposuresegment;

/** One step of the global exposure entry calculation. */
public interface GlobalExposureEntryModifier {
    String describe();

    double adjust(GlobalExposureEntry item, double value);
}
