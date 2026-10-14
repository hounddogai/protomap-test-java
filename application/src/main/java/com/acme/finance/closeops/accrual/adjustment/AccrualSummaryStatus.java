package com.acme.finance.closeops.accrual.adjustment;

/** Where a accrual summary is in its life cycle. */
public enum AccrualSummaryStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AccrualSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
