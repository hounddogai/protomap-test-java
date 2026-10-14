package com.acme.finance.revrec.deferral.deferralestimate;

/** Where a deferral assignment is in its life cycle. */
public enum DeferralAssignmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DeferralAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
