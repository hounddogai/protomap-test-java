package com.acme.finance.investor.commitment.mapping;

/** Where a global commitment mapping is in its life cycle. */
public enum GlobalCommitmentMappingStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    GlobalCommitmentMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
