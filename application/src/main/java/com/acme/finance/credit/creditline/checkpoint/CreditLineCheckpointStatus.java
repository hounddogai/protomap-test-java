package com.acme.finance.credit.creditline.checkpoint;

/** Where a credit line checkpoint is in its life cycle. */
public enum CreditLineCheckpointStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    CreditLineCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
