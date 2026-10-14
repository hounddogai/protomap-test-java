package com.acme.finance.leasing.renewal.renewalschedule;

/** Where a batched renewal group is in its life cycle. */
public enum BatchedRenewalGroupStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    BatchedRenewalGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
