package com.acme.finance.fpna.headcountplan.planbundle;

/** Where a headcount plan group is in its life cycle. */
public enum HeadcountPlanGroupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    HeadcountPlanGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
