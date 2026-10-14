package com.acme.finance.credit.creditline.milestone;

/** Where a credit line snapshot is in its life cycle. */
public enum CreditLineSnapshotStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CreditLineSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
