package com.acme.finance.fpna.planversion.versionthreshold;

/** Where a plan version schedule is in its life cycle. */
public enum PlanVersionScheduleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PlanVersionScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
