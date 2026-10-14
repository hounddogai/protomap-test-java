package com.acme.finance.cashmgmt.pool.poolbudget;

/** Where a legacy pool plan is in its life cycle. */
public enum LegacyPoolPlanStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LegacyPoolPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
