package com.acme.finance.credit.covenant.tier;

/** Where a rolling covenant threshold is in its life cycle. */
public enum RollingCovenantThresholdStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RollingCovenantThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
