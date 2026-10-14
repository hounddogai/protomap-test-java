package com.acme.finance.fpna.planversion.tier;

/** Where a scheduled plan version tier is in its life cycle. */
public enum ScheduledPlanVersionTierStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ScheduledPlanVersionTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
