package com.acme.finance.cashmgmt.sweep.target;

/** Where a global sweep assignment is in its life cycle. */
public enum GlobalSweepAssignmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    GlobalSweepAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
