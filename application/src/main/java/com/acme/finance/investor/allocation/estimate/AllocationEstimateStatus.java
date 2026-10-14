package com.acme.finance.investor.allocation.estimate;

/** Where a allocation estimate is in its life cycle. */
public enum AllocationEstimateStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AllocationEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
