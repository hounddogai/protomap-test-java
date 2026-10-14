package com.acme.finance.fpna.planversion.baseline;

/** Where a scheduled plan version request is in its life cycle. */
public enum ScheduledPlanVersionRequestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ScheduledPlanVersionRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
