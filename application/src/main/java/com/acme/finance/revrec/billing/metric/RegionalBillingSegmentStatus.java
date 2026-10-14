package com.acme.finance.revrec.billing.metric;

/** Where a regional billing segment is in its life cycle. */
public enum RegionalBillingSegmentStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    RegionalBillingSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
