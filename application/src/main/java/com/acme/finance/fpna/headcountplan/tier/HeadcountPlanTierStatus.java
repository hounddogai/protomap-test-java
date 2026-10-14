package com.acme.finance.fpna.headcountplan.tier;

/** Where a headcount plan tier is in its life cycle. */
public enum HeadcountPlanTierStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    HeadcountPlanTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
