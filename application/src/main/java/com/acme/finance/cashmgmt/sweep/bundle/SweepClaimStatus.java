package com.acme.finance.cashmgmt.sweep.bundle;

/** Where a sweep claim is in its life cycle. */
public enum SweepClaimStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    SweepClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
