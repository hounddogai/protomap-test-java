package com.acme.finance.leasing.renewal.claim;

/** Where a renewal milestone is in its life cycle. */
public enum RenewalMilestoneStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RenewalMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
