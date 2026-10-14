package com.acme.finance.credit.exposure.group;

/** One step of the exposure policy calculation. */
public interface ExposurePolicyAdjuster {
    String describe();

    double adjust(ExposurePolicy item, double value);
}
