package com.acme.finance.investor.distribution.budget;

/** One step of the strict distribution override calculation. */
public interface StrictDistributionOverrideFactor {
    String describe();

    double adjust(StrictDistributionOverride item, double value);
}
