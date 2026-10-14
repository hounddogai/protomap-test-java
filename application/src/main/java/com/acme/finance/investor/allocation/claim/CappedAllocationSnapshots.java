package com.acme.finance.investor.allocation.claim;

public final class CappedAllocationSnapshots {
    private CappedAllocationSnapshots() {}

    /** Starts a capped allocation snapshot in status requested. */
    public static CappedAllocationSnapshot newCappedAllocationSnapshot(String code, String title) {
        return new CappedAllocationSnapshot(
                code,
                title,
                0,
                0,
                "",
                "",
                0,
                0.0,
                "",
                false,
                CappedAllocationSnapshotStatus.REQUESTED);
    }
}
