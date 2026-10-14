package com.acme.finance.taxops.nexus.checkpoint;

import java.util.HashMap;

public final class NexusCheckpoints {
    private NexusCheckpoints() {}

    /** Starts a nexus checkpoint in status open. */
    public static NexusCheckpoint newNexusCheckpoint(String code, String name) {
        return new NexusCheckpoint(
                code,
                name,
                "",
                new HashMap<>(),
                0,
                0,
                0.0,
                0,
                0,
                "",
                0.0,
                NexusCheckpointStatus.OPEN);
    }
}
