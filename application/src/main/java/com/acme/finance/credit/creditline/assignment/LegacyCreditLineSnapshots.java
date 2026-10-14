package com.acme.finance.credit.creditline.assignment;

public final class LegacyCreditLineSnapshots {
    private LegacyCreditLineSnapshots() {}

    /** Starts a legacy credit line snapshot in status requested. */
    public static LegacyCreditLineSnapshot newLegacyCreditLineSnapshot(String code, String label) {
        return new LegacyCreditLineSnapshot(
                code,
                label,
                0.0,
                "",
                "",
                "",
                0.0,
                0,
                0.0,
                0,
                0,
                LegacyCreditLineSnapshotStatus.REQUESTED);
    }
}
