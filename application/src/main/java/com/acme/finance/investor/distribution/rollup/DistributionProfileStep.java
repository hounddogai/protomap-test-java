package com.acme.finance.investor.distribution.rollup;

/** One step of the distribution profile calculation. */
public interface DistributionProfileStep {
    String describe();

    double adjust(DistributionProfile item, double value);
}
