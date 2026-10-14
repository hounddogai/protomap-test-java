package com.acme.finance.cashmgmt.pool.slot;

/** Where a manual pool assignment is in its life cycle. */
public enum ManualPoolAssignmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ManualPoolAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
