package com.acme.finance.investor.allocation.allocationitem;

/** Where a allocation score is in its life cycle. */
public enum AllocationScoreStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AllocationScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
