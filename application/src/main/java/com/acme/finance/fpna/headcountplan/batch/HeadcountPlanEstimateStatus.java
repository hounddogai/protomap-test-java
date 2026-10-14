package com.acme.finance.fpna.headcountplan.batch;

/** Where a headcount plan estimate is in its life cycle. */
public enum HeadcountPlanEstimateStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    HeadcountPlanEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
