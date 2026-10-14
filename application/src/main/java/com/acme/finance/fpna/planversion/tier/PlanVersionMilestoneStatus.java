package com.acme.finance.fpna.planversion.tier;

/** Where a plan version milestone is in its life cycle. */
public enum PlanVersionMilestoneStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PlanVersionMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
