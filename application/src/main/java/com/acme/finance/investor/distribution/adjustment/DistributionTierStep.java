package com.acme.finance.investor.distribution.adjustment;

/** One step of the distribution tier calculation. */
public interface DistributionTierStep {
    String describe();

    double adjust(DistributionTier item, double value);
}
