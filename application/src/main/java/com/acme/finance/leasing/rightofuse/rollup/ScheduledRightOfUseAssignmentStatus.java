package com.acme.finance.leasing.rightofuse.rollup;

/** Where a scheduled right of use assignment is in its life cycle. */
public enum ScheduledRightOfUseAssignmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScheduledRightOfUseAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
