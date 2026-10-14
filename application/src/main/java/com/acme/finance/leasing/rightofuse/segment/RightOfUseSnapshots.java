package com.acme.finance.leasing.rightofuse.segment;

import java.util.ArrayList;

public final class RightOfUseSnapshots {
    private RightOfUseSnapshots() {}

    /** Starts a right of use snapshot in status proposed. */
    public static RightOfUseSnapshot newRightOfUseSnapshot(String code, String name) {
        return new RightOfUseSnapshot(
                code,
                name,
                new ArrayList<>(),
                false,
                0.0,
                0,
                0,
                0.0,
                0.0,
                "",
                RightOfUseSnapshotStatus.PROPOSED);
    }
}
