package com.acme.finance.investor.commitment.target;

/** Where a scheduled commitment threshold is in its life cycle. */
public enum ScheduledCommitmentThresholdStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ScheduledCommitmentThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
