package com.acme.finance.spendctl.purchasecard.cardmilestone;

/** Where a scheduled purchase card summary is in its life cycle. */
public enum ScheduledPurchaseCardSummaryStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ScheduledPurchaseCardSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
