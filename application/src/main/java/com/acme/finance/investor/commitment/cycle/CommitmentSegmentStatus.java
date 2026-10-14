package com.acme.finance.investor.commitment.cycle;

/** Where a commitment segment is in its life cycle. */
public enum CommitmentSegmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CommitmentSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
