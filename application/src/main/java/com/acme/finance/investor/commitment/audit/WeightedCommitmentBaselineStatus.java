package com.acme.finance.investor.commitment.audit;

/** Where a weighted commitment baseline is in its life cycle. */
public enum WeightedCommitmentBaselineStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    WeightedCommitmentBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
