package com.acme.finance.investor.distribution.assignment;

/** One step of the primary distribution target calculation. */
public interface PrimaryDistributionTargetStep {
    String describe();

    double adjust(PrimaryDistributionTarget item, double value);
}
