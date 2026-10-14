package com.acme.finance.investor.distribution.batch;

/** One step of the regional distribution manifest calculation. */
public interface RegionalDistributionManifestAdjuster {
    String describe();

    double adjust(RegionalDistributionManifest item, double value);
}
