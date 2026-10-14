package com.acme.finance.leasing.rightofuse.assignment;

/** Where a manual right of use assignment is in its life cycle. */
public enum ManualRightOfUseAssignmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ManualRightOfUseAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
