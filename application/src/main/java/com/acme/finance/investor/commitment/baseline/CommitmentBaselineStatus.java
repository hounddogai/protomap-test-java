package com.acme.finance.investor.commitment.baseline;

/** Where a commitment baseline is in its life cycle. */
public enum CommitmentBaselineStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CommitmentBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
