package com.acme.finance.closeops.elimination.eliminationdraft;

/** Where a strict elimination segment is in its life cycle. */
public enum StrictEliminationSegmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StrictEliminationSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
