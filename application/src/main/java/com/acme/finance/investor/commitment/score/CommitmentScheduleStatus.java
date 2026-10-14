package com.acme.finance.investor.commitment.score;

/** Where a commitment schedule is in its life cycle. */
public enum CommitmentScheduleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CommitmentScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
