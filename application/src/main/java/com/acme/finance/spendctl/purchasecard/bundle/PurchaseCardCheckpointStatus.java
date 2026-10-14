package com.acme.finance.spendctl.purchasecard.bundle;

/** Where a purchase card checkpoint is in its life cycle. */
public enum PurchaseCardCheckpointStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PurchaseCardCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
