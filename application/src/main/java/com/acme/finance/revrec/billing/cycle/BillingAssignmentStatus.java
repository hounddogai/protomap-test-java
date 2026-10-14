package com.acme.finance.revrec.billing.cycle;

/** Where a billing assignment is in its life cycle. */
public enum BillingAssignmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    BillingAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
