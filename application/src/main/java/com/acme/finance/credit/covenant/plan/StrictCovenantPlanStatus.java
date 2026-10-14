package com.acme.finance.credit.covenant.plan;

/** Where a strict covenant plan is in its life cycle. */
public enum StrictCovenantPlanStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    StrictCovenantPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
