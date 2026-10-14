package com.acme.finance.investor.distribution.distributionsnapshot;

public final class LegacyDistributionSnapshots {
    private LegacyDistributionSnapshots() {}

    /** Starts a legacy distribution snapshot in status idle. */
    public static LegacyDistributionSnapshot newLegacyDistributionSnapshot(String code, String label) {
        return new LegacyDistributionSnapshot(
                code,
                label,
                0,
                "",
                0.0,
                "",
                "",
                0,
                "",
                "",
                "",
                LegacyDistributionSnapshotStatus.IDLE);
    }
}
