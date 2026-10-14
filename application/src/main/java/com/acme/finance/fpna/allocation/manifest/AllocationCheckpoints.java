package com.acme.finance.fpna.allocation.manifest;

import java.util.HashMap;

public final class AllocationCheckpoints {
    private AllocationCheckpoints() {}

    /** Starts a allocation checkpoint in status open. */
    public static AllocationCheckpoint newAllocationCheckpoint(String code, String title) {
        return new AllocationCheckpoint(code, title, 0.0, new HashMap<>(), 0, "", AllocationCheckpointStatus.OPEN);
    }
}
