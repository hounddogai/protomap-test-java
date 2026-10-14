package com.acme.finance.spendctl.policybreach.review;

/** Where a policy breach assignment is in its life cycle. */
public enum PolicyBreachAssignmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PolicyBreachAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
