package com.acme.finance.revrec.billing.digest;

/** Where a billing snapshot is in its life cycle. */
public enum BillingSnapshotStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    BillingSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
