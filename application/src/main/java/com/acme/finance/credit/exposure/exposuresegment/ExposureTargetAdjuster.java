package com.acme.finance.credit.exposure.exposuresegment;

/** One step of the exposure target calculation. */
public interface ExposureTargetAdjuster {
    String describe();

    double adjust(ExposureTarget item, double value);
}
