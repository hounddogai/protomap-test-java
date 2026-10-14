package com.acme.finance.credit.exposure.budget;

/** One step of the tiered exposure bundle calculation. */
public interface TieredExposureBundleStep {
    String describe();

    double adjust(TieredExposureBundle item, double value);
}
