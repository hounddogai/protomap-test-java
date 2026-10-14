package com.acme.finance.investor.distribution.rollup;

/** One step of the distribution target calculation. */
public interface DistributionTargetStep {
    String describe();

    double adjust(DistributionTarget item, double value);
}
