package com.acme.finance.cashmgmt.pool.poolbudget;

/** Where a fallback pool policy is in its life cycle. */
public enum FallbackPoolPolicyStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    FallbackPoolPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
