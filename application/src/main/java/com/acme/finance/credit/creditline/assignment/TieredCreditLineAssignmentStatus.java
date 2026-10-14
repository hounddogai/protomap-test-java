package com.acme.finance.credit.creditline.assignment;

/** Where a tiered credit line assignment is in its life cycle. */
public enum TieredCreditLineAssignmentStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    TieredCreditLineAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
