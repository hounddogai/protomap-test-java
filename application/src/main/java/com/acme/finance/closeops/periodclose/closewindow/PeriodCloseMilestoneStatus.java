package com.acme.finance.closeops.periodclose.closewindow;

/** Where a period close milestone is in its life cycle. */
public enum PeriodCloseMilestoneStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PeriodCloseMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
