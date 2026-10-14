package com.acme.finance.investor.commitment.milestone;

/** Where a commitment mapping is in its life cycle. */
public enum CommitmentMappingStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CommitmentMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
