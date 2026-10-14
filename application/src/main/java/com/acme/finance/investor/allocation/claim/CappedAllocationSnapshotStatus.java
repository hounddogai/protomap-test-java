package com.acme.finance.investor.allocation.claim;

/** Where a capped allocation snapshot is in its life cycle. */
public enum CappedAllocationSnapshotStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CappedAllocationSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
