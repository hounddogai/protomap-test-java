package com.acme.finance.taxops.taxreturn.batch;

/** Where a capped tax return checkpoint is in its life cycle. */
public enum CappedTaxReturnCheckpointStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    CappedTaxReturnCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
