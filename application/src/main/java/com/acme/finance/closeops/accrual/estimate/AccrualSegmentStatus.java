package com.acme.finance.closeops.accrual.estimate;

/** Where a accrual segment is in its life cycle. */
public enum AccrualSegmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AccrualSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
