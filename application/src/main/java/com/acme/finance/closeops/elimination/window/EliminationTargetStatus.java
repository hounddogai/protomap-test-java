package com.acme.finance.closeops.elimination.window;

/** Where a elimination target is in its life cycle. */
public enum EliminationTargetStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    EliminationTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
