package com.acme.finance.investor.commitment.baseline;

/** Where a global commitment window is in its life cycle. */
public enum GlobalCommitmentWindowStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    GlobalCommitmentWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
