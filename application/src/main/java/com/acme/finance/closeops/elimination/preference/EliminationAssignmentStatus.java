package com.acme.finance.closeops.elimination.preference;

/** Where a elimination assignment is in its life cycle. */
public enum EliminationAssignmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    EliminationAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
