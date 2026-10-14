package com.acme.finance.leasing.rightofuse.snapshot;

public final class PrimaryRightOfUseSnapshots {
    private PrimaryRightOfUseSnapshots() {}

    /** Starts a primary right of use snapshot in status proposed. */
    public static PrimaryRightOfUseSnapshot newPrimaryRightOfUseSnapshot(String code, String name) {
        return new PrimaryRightOfUseSnapshot(
                code,
                name,
                0.0,
                "",
                false,
                0,
                0,
                false,
                "",
                PrimaryRightOfUseSnapshotStatus.PROPOSED);
    }
}
