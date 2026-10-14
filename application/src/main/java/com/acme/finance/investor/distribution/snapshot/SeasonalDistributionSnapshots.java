package com.acme.finance.investor.distribution.snapshot;

public final class SeasonalDistributionSnapshots {
    private SeasonalDistributionSnapshots() {}

    /** Starts a seasonal distribution snapshot in status proposed. */
    public static SeasonalDistributionSnapshot newSeasonalDistributionSnapshot(String code, String label) {
        return new SeasonalDistributionSnapshot(code, label, "", false, 0, SeasonalDistributionSnapshotStatus.PROPOSED);
    }
}
