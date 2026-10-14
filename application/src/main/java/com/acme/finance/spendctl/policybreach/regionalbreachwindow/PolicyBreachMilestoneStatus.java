package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

/** Where a policy breach milestone is in its life cycle. */
public enum PolicyBreachMilestoneStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PolicyBreachMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
