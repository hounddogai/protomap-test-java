package com.acme.finance.fpna.headcountplan.claim;

/** Where a fallback headcount plan summary is in its life cycle. */
public enum FallbackHeadcountPlanSummaryStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    FallbackHeadcountPlanSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
