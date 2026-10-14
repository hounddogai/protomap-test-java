package com.acme.finance.leasing.renewal.proposal;

/** Where a weighted renewal override is in its life cycle. */
public enum WeightedRenewalOverrideStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    WeightedRenewalOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
