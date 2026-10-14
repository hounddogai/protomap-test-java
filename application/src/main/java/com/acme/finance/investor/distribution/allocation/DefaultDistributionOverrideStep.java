package com.acme.finance.investor.distribution.allocation;

/** One step of the default distribution override calculation. */
public interface DefaultDistributionOverrideStep {
    String describe();

    double adjust(DefaultDistributionOverride item, double value);
}
