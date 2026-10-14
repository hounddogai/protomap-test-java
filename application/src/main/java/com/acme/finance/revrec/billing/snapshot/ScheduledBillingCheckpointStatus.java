package com.acme.finance.revrec.billing.snapshot;

/** Where a scheduled billing checkpoint is in its life cycle. */
public enum ScheduledBillingCheckpointStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ScheduledBillingCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
