package com.acme.finance.investor.distribution.proposal;

/** One step of the distribution milestone calculation. */
public interface DistributionMilestoneFactor {
    String describe();

    double adjust(DistributionMilestone item, double value);
}
