package com.acme.finance.fpna.allocation.request;

/** Where a primary allocation profile is in its life cycle. */
public enum PrimaryAllocationProfileStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PrimaryAllocationProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
