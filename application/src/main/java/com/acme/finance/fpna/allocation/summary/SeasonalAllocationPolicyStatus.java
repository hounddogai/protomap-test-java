package com.acme.finance.fpna.allocation.summary;

/** Where a seasonal allocation policy is in its life cycle. */
public enum SeasonalAllocationPolicyStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    SeasonalAllocationPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
