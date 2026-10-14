package com.acme.finance.investor.commitment.milestone;

/** Where a commitment metric is in its life cycle. */
public enum CommitmentMetricStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CommitmentMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
