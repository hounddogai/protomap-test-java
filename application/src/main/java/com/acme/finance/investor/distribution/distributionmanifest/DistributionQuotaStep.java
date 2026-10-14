package com.acme.finance.investor.distribution.distributionmanifest;

/** One step of the distribution quota calculation. */
public interface DistributionQuotaStep {
    String describe();

    double adjust(DistributionQuota item, double value);
}
