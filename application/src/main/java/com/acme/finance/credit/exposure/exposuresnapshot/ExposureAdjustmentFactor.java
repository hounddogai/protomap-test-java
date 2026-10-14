package com.acme.finance.credit.exposure.exposuresnapshot;

/** One step of the exposure adjustment calculation. */
public interface ExposureAdjustmentFactor {
    String describe();

    double adjust(ExposureAdjustment item, double value);
}
