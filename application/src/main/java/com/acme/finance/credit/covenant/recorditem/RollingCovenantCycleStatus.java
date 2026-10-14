package com.acme.finance.credit.covenant.recorditem;

/** Where a rolling covenant cycle is in its life cycle. */
public enum RollingCovenantCycleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RollingCovenantCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
