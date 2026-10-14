package com.acme.finance.credit.exposure.threshold;

/** One step of the exposure rollup calculation. */
public interface ExposureRollupFactor {
    String describe();

    double adjust(ExposureRollup item, double value);
}
