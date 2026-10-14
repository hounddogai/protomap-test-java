package com.acme.finance.leasing.rightofuse.assignment;

/** Where a legacy right of use assignment is in its life cycle. */
public enum LegacyRightOfUseAssignmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LegacyRightOfUseAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
