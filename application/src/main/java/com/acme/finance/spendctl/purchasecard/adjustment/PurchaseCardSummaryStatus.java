package com.acme.finance.spendctl.purchasecard.adjustment;

/** Where a purchase card summary is in its life cycle. */
public enum PurchaseCardSummaryStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PurchaseCardSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
