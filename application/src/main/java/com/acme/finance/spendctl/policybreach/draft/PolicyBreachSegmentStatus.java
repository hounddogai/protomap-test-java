package com.acme.finance.spendctl.policybreach.draft;

/** Where a policy breach segment is in its life cycle. */
public enum PolicyBreachSegmentStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PolicyBreachSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
