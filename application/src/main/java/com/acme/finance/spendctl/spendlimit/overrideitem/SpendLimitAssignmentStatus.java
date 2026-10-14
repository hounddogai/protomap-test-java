package com.acme.finance.spendctl.spendlimit.overrideitem;

/** Where a spend limit assignment is in its life cycle. */
public enum SpendLimitAssignmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    SpendLimitAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
