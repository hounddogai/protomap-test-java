package com.acme.finance.taxops.taxreturn.score;

/** Where a tax return snapshot is in its life cycle. */
public enum TaxReturnSnapshotStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    TaxReturnSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
