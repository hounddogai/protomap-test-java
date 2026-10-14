package com.acme.finance.investor.commitment.snapshot;

/** Where a commitment bundle is in its life cycle. */
public enum CommitmentBundleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CommitmentBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
