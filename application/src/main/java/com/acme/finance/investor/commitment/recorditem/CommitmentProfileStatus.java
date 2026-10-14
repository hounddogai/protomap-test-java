package com.acme.finance.investor.commitment.recorditem;

/** Where a commitment profile is in its life cycle. */
public enum CommitmentProfileStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CommitmentProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
