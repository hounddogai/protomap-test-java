package com.acme.finance.investor.distribution.distributionmanifest;

/** One step of the distribution entry calculation. */
public interface DistributionEntryModifier {
    String describe();

    double adjust(DistributionEntry item, double value);
}
