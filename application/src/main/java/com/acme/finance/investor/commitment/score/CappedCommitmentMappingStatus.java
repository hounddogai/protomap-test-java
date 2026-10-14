package com.acme.finance.investor.commitment.score;

/** Where a capped commitment mapping is in its life cycle. */
public enum CappedCommitmentMappingStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    CappedCommitmentMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
