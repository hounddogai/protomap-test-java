package com.acme.finance.cashmgmt.pool.milestone;

/** Where a pool rule is in its life cycle. */
public enum PoolRuleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PoolRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
