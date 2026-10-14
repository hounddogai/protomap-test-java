package com.acme.finance.credit.limitbreach.baseline;

/** Where a pending limit breach digest is in its life cycle. */
public enum PendingLimitBreachDigestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PendingLimitBreachDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
