package com.acme.finance.investor.distribution.target;

/** One step of the distribution manifest calculation. */
public interface DistributionManifestFactor {
    String describe();

    double adjust(DistributionManifest item, double value);
}
