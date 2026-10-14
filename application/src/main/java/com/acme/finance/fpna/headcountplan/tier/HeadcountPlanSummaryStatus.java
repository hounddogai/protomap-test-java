package com.acme.finance.fpna.headcountplan.tier;

/** Where a headcount plan summary is in its life cycle. */
public enum HeadcountPlanSummaryStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    HeadcountPlanSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
