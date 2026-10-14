package com.acme.finance.investor.commitment.baseline;

/** Where a commitment preference is in its life cycle. */
public enum CommitmentPreferenceStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CommitmentPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
