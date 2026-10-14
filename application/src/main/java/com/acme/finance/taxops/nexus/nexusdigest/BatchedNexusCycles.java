package com.acme.finance.taxops.nexus.nexusdigest;

public final class BatchedNexusCycles {
    private BatchedNexusCycles() {}

    /** Starts a batched nexus cycle in status draft. */
    public static BatchedNexusCycle newBatchedNexusCycle(String code, String label) {
        return new BatchedNexusCycle(code, label, "", "", "", "", 0.0, "", 0, "", "", BatchedNexusCycleStatus.DRAFT);
    }
}
