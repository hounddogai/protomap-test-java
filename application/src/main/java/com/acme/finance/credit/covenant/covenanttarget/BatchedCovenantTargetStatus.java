package com.acme.finance.credit.covenant.covenanttarget;

/** Where a batched covenant target is in its life cycle. */
public enum BatchedCovenantTargetStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    BatchedCovenantTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
