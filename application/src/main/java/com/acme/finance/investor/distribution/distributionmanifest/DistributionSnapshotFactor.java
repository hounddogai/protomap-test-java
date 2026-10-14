package com.acme.finance.investor.distribution.distributionmanifest;

/** One step of the distribution snapshot calculation. */
public interface DistributionSnapshotFactor {
    String describe();

    double adjust(DistributionSnapshot item, double value);
}
