package com.acme.finance.investor.allocation.snapshot;

/** Where a legacy allocation snapshot is in its life cycle. */
public enum LegacyAllocationSnapshotStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LegacyAllocationSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
