package com.acme.finance.closeops.elimination.claim;

/** Where a default elimination variance is in its life cycle. */
public enum DefaultEliminationVarianceStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    DefaultEliminationVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
