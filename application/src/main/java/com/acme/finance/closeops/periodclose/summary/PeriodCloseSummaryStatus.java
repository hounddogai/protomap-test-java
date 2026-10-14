package com.acme.finance.closeops.periodclose.summary;

/** Where a period close summary is in its life cycle. */
public enum PeriodCloseSummaryStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PeriodCloseSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
