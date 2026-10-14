package com.acme.finance.closeops.elimination.slot;

/** Where a strict elimination target is in its life cycle. */
public enum StrictEliminationTargetStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    StrictEliminationTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
