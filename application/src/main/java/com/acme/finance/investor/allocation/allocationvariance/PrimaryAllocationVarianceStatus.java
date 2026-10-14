package com.acme.finance.investor.allocation.allocationvariance;

/** Where a primary allocation variance is in its life cycle. */
public enum PrimaryAllocationVarianceStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PrimaryAllocationVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
