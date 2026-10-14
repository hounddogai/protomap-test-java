package com.acme.finance.investor.distribution.snapshot;

/** One step of the seasonal distribution snapshot calculation. */
public interface SeasonalDistributionSnapshotFactor {
    String describe();

    double adjust(SeasonalDistributionSnapshot item, double value);
}
