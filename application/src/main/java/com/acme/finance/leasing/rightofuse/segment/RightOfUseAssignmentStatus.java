package com.acme.finance.leasing.rightofuse.segment;

/** Where a right of use assignment is in its life cycle. */
public enum RightOfUseAssignmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RightOfUseAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
