package com.acme.finance.fpna.headcountplan.claim;

/** Where a primary headcount plan estimate is in its life cycle. */
public enum PrimaryHeadcountPlanEstimateStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PrimaryHeadcountPlanEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
