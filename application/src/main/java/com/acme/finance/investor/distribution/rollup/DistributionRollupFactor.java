package com.acme.finance.investor.distribution.rollup;

/** One step of the distribution rollup calculation. */
public interface DistributionRollupFactor {
    String describe();

    double adjust(DistributionRollup item, double value);
}
