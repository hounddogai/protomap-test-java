package com.acme.finance.fpna.headcountplan.draft;

/** Where a regional headcount plan group is in its life cycle. */
public enum RegionalHeadcountPlanGroupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RegionalHeadcountPlanGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
