package com.acme.finance.credit.exposure.policy;

/** One step of the manual exposure policy calculation. */
public interface ManualExposurePolicyAdjuster {
    String describe();

    double adjust(ManualExposurePolicy item, double value);
}
