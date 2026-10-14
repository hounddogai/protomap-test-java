package com.acme.finance.leasing.renewal.reservation;

/** Where a renewal adjustment is in its life cycle. */
public enum RenewalAdjustmentStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RenewalAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
