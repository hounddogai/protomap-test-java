package com.acme.finance.investor.commitment.proposal;

/** Where a pending commitment window is in its life cycle. */
public enum PendingCommitmentWindowStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PendingCommitmentWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
