package com.acme.finance.regreport.filing.tier;

/** One step of the strict filing variance calculation. */
public interface StrictFilingVarianceModifier {
    String describe();

    double adjust(StrictFilingVariance item, double value);
}
