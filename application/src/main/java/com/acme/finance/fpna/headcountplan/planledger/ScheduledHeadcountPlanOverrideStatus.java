package com.acme.finance.fpna.headcountplan.planledger;

/** Where a scheduled headcount plan override is in its life cycle. */
public enum ScheduledHeadcountPlanOverrideStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ScheduledHeadcountPlanOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
