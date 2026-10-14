package com.acme.finance.spendctl.purchasecard.snapshot;

/** Where a scheduled purchase card checkpoint is in its life cycle. */
public enum ScheduledPurchaseCardCheckpointStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ScheduledPurchaseCardCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
