package com.acme.finance.closeops.periodclose.recorditem;

/** Where a strict period close summary is in its life cycle. */
public enum StrictPeriodCloseSummaryStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    StrictPeriodCloseSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
