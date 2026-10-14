package com.acme.finance.revrec.deferral.summary;

/** Where a deferral milestone is in its life cycle. */
public enum DeferralMilestoneStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DeferralMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
