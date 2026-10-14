package com.acme.finance.investor.commitment.draft;

/** Where a commitment tier is in its life cycle. */
public enum CommitmentTierStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CommitmentTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
