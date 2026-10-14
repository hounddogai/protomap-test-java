package com.acme.finance.investor.allocation.claim;

public final class AllocationSnapshots {
    private AllocationSnapshots() {}

    /** Starts a allocation snapshot in status planned. */
    public static AllocationSnapshot newAllocationSnapshot(String code, String label) {
        return new AllocationSnapshot(
                code,
                label,
                "",
                false,
                0,
                0.0,
                false,
                0.0,
                0.0,
                "",
                "",
                AllocationSnapshotStatus.PLANNED);
    }
}
