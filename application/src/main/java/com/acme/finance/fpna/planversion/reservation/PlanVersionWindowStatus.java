package com.acme.finance.fpna.planversion.reservation;

/** Where a plan version window is in its life cycle. */
public enum PlanVersionWindowStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PlanVersionWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
