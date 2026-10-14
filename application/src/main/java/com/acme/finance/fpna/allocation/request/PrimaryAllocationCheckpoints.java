package com.acme.finance.fpna.allocation.request;

public final class PrimaryAllocationCheckpoints {
    private PrimaryAllocationCheckpoints() {}

    /** Starts a primary allocation checkpoint in status created. */
    public static PrimaryAllocationCheckpoint newPrimaryAllocationCheckpoint(String code, String name) {
        return new PrimaryAllocationCheckpoint(
                code,
                name,
                false,
                0.0,
                0.0,
                "",
                "",
                PrimaryAllocationCheckpointStatus.CREATED);
    }
}
