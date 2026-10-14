package com.acme.finance.investor.distribution.adjustment;

/** One step of the distribution bundle calculation. */
public interface DistributionBundleStep {
    String describe();

    double adjust(DistributionBundle item, double value);
}
