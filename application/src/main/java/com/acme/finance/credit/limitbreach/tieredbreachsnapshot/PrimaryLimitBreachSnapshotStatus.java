package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

/** Where a primary limit breach snapshot is in its life cycle. */
public enum PrimaryLimitBreachSnapshotStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PrimaryLimitBreachSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
