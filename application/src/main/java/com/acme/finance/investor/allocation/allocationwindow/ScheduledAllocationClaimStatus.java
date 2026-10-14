package com.acme.finance.investor.allocation.allocationwindow;

/** Where a scheduled allocation claim is in its life cycle. */
public enum ScheduledAllocationClaimStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ScheduledAllocationClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
