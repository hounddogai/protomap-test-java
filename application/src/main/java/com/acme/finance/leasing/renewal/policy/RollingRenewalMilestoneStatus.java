package com.acme.finance.leasing.renewal.policy;

/** Where a rolling renewal milestone is in its life cycle. */
public enum RollingRenewalMilestoneStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RollingRenewalMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
