package com.acme.finance.regreport.filing.snapshot;

public final class RegionalFilingSnapshots {
    private RegionalFilingSnapshots() {}

    /** Starts a regional filing snapshot in status draft. */
    public static RegionalFilingSnapshot newRegionalFilingSnapshot(String code, String label) {
        return new RegionalFilingSnapshot(
                code,
                label,
                0,
                0.0,
                0,
                0,
                0.0,
                false,
                0.0,
                "",
                "",
                RegionalFilingSnapshotStatus.DRAFT);
    }
}
