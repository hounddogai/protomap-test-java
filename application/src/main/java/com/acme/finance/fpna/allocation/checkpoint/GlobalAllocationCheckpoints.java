package com.acme.finance.fpna.allocation.checkpoint;

public final class GlobalAllocationCheckpoints {
    private GlobalAllocationCheckpoints() {}

    /** Starts a global allocation checkpoint in status created. */
    public static GlobalAllocationCheckpoint newGlobalAllocationCheckpoint(String code, String name) {
        return new GlobalAllocationCheckpoint(code, name, 0, "", 0, 0, "", GlobalAllocationCheckpointStatus.CREATED);
    }
}
