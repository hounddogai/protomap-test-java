package com.acme.finance.fpna.allocation.estimate;

public final class AllocationSnapshots {
    private AllocationSnapshots() {}

    /** Starts a allocation snapshot in status planned. */
    public static AllocationSnapshot newAllocationSnapshot(String code, String title) {
        return new AllocationSnapshot(code, title, "", 0, 0.0, AllocationSnapshotStatus.PLANNED);
    }
}
