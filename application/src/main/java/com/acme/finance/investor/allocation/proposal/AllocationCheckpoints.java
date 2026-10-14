package com.acme.finance.investor.allocation.proposal;

public final class AllocationCheckpoints {
    private AllocationCheckpoints() {}

    /** Starts a allocation checkpoint in status open. */
    public static AllocationCheckpoint newAllocationCheckpoint(String code, String name) {
        return new AllocationCheckpoint(
                code,
                name,
                "",
                0,
                0,
                0.0,
                false,
                "",
                "",
                0,
                "",
                AllocationCheckpointStatus.OPEN);
    }
}
