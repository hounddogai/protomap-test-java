package com.acme.finance.cashmgmt.pool.rule;

/** Where a pending pool rule is in its life cycle. */
public enum PendingPoolRuleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PendingPoolRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
