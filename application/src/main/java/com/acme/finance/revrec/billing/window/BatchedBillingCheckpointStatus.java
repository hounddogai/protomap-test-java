package com.acme.finance.revrec.billing.window;

/** Where a batched billing checkpoint is in its life cycle. */
public enum BatchedBillingCheckpointStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    BatchedBillingCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
