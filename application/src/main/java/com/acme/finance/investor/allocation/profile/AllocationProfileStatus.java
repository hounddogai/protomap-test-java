package com.acme.finance.investor.allocation.profile;

/** Where a allocation profile is in its life cycle. */
public enum AllocationProfileStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AllocationProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
