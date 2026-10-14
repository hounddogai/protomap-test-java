package com.acme.finance.fpna.headcountplan.checkpoint;

/** Where a headcount plan reservation is in its life cycle. */
public enum HeadcountPlanReservationStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    HeadcountPlanReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
