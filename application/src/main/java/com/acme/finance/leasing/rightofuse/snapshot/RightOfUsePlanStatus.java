package com.acme.finance.leasing.rightofuse.snapshot;

/** Where a right of use plan is in its life cycle. */
public enum RightOfUsePlanStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RightOfUsePlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
