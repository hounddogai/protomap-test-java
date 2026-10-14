package com.acme.finance.credit.creditline.assignment;

/** Where a legacy credit line snapshot is in its life cycle. */
public enum LegacyCreditLineSnapshotStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LegacyCreditLineSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
