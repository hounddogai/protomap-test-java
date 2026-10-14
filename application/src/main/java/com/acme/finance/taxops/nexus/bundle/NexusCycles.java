package com.acme.finance.taxops.nexus.bundle;

public final class NexusCycles {
    private NexusCycles() {}

    /** Starts a nexus cycle in status created. */
    public static NexusCycle newNexusCycle(String code, String name) {
        return new NexusCycle(code, name, "", "", "", 0, 0.0, NexusCycleStatus.CREATED);
    }
}
