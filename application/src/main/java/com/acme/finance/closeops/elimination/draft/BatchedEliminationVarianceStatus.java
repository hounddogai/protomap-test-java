package com.acme.finance.closeops.elimination.draft;

/** Where a batched elimination variance is in its life cycle. */
public enum BatchedEliminationVarianceStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    BatchedEliminationVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
