package com.acme.finance.taxops.filing.entry;

/** One step of the default filing variance calculation. */
public interface DefaultFilingVarianceAdjuster {
    String describe();

    double adjust(DefaultFilingVariance item, double value);
}
