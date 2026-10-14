package com.acme.finance.regreport.statutoryreturn.entry;

/** Where a primary statutory return batch is in its life cycle. */
public enum PrimaryStatutoryReturnBatchStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PrimaryStatutoryReturnBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
