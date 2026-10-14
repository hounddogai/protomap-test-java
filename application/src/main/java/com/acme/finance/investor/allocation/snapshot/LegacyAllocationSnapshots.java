package com.acme.finance.investor.allocation.snapshot;

public final class LegacyAllocationSnapshots {
    private LegacyAllocationSnapshots() {}

    /** Starts a legacy allocation snapshot in status requested. */
    public static LegacyAllocationSnapshot newLegacyAllocationSnapshot(String code, String title) {
        return new LegacyAllocationSnapshot(
                code,
                title,
                "",
                "",
                0,
                0,
                0,
                0,
                0,
                0.0,
                LegacyAllocationSnapshotStatus.REQUESTED);
    }
}
