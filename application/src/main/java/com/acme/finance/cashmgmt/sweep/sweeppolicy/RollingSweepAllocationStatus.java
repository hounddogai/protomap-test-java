package com.acme.finance.cashmgmt.sweep.sweeppolicy;

/** Where a rolling sweep allocation is in its life cycle. */
public enum RollingSweepAllocationStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RollingSweepAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
