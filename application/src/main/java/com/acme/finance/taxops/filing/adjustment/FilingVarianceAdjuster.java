package com.acme.finance.taxops.filing.adjustment;

/** One step of the filing variance calculation. */
public interface FilingVarianceAdjuster {
    String describe();

    double adjust(FilingVariance item, double value);
}
