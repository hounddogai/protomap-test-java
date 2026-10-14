package com.acme.finance.investor.allocation.claim;

/** Where a allocation milestone is in its life cycle. */
public enum AllocationMilestoneStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AllocationMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
