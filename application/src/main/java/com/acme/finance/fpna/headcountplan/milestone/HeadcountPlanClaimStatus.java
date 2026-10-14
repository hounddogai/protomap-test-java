package com.acme.finance.fpna.headcountplan.milestone;

/** Where a headcount plan claim is in its life cycle. */
public enum HeadcountPlanClaimStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    HeadcountPlanClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
