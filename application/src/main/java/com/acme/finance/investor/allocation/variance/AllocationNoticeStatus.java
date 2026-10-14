package com.acme.finance.investor.allocation.variance;

/** Where a allocation notice is in its life cycle. */
public enum AllocationNoticeStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AllocationNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
