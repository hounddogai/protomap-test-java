package com.acme.finance.credit.creditline.audit;

/** Where a pending credit line window is in its life cycle. */
public enum PendingCreditLineWindowStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PendingCreditLineWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
