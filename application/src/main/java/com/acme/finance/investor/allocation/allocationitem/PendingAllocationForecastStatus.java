package com.acme.finance.investor.allocation.allocationitem;

/** Where a pending allocation forecast is in its life cycle. */
public enum PendingAllocationForecastStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PendingAllocationForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
