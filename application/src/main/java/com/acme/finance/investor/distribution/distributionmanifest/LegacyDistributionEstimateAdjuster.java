package com.acme.finance.investor.distribution.distributionmanifest;

/** One step of the legacy distribution estimate calculation. */
public interface LegacyDistributionEstimateAdjuster {
    String describe();

    double adjust(LegacyDistributionEstimate item, double value);
}
