package com.acme.finance.closeops.periodclose.rule;

/** Where a period close assignment is in its life cycle. */
public enum PeriodCloseAssignmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PeriodCloseAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
