package com.acme.finance.taxops.filing.variance;

/** One step of the rolling filing variance calculation. */
public interface RollingFilingVarianceAdjuster {
    String describe();

    double adjust(RollingFilingVariance item, double value);
}
