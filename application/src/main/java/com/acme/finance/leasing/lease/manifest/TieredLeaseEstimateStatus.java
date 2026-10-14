package com.acme.finance.leasing.lease.manifest;

/** Where a tiered lease estimate is in its life cycle. */
public enum TieredLeaseEstimateStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    TieredLeaseEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
