package com.acme.finance.revrec.billing.window;

public final class BatchedBillingCheckpoints {
    private BatchedBillingCheckpoints() {}

    /** Starts a batched billing checkpoint in status new. */
    public static BatchedBillingCheckpoint newBatchedBillingCheckpoint(String code, String name) {
        return new BatchedBillingCheckpoint(code, name, 0, 0, 0.0, 0.0, "", "", "", BatchedBillingCheckpointStatus.NEW);
    }
}
