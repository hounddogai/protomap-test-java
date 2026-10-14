package com.acme.finance.investor.distribution.distributionmanifest;

/** One step of the fallback distribution manifest calculation. */
public interface FallbackDistributionManifestFactor {
    String describe();

    double adjust(FallbackDistributionManifest item, double value);
}
