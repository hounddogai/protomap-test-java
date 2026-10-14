package com.acme.finance.investor.distribution.claim;

/** One step of the distribution override calculation. */
public interface DistributionOverrideStep {
    String describe();

    double adjust(DistributionOverride item, double value);
}
