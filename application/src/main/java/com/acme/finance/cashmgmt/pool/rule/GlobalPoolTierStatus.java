package com.acme.finance.cashmgmt.pool.rule;

/** Where a global pool tier is in its life cycle. */
public enum GlobalPoolTierStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    GlobalPoolTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
