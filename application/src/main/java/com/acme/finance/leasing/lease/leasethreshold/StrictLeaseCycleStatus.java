package com.acme.finance.leasing.lease.leasethreshold;

/** Where a strict lease cycle is in its life cycle. */
public enum StrictLeaseCycleStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    StrictLeaseCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
