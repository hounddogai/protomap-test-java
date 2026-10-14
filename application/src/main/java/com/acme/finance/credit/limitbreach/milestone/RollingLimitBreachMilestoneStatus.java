package com.acme.finance.credit.limitbreach.milestone;

/** Where a rolling limit breach milestone is in its life cycle. */
public enum RollingLimitBreachMilestoneStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RollingLimitBreachMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
