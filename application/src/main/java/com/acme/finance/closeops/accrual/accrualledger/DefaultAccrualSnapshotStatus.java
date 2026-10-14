package com.acme.finance.closeops.accrual.accrualledger;

/** Where a default accrual snapshot is in its life cycle. */
public enum DefaultAccrualSnapshotStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    DefaultAccrualSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
