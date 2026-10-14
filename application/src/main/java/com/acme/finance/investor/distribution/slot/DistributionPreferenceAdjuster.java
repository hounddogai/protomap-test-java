package com.acme.finance.investor.distribution.slot;

/** One step of the distribution preference calculation. */
public interface DistributionPreferenceAdjuster {
    String describe();

    double adjust(DistributionPreference item, double value);
}
