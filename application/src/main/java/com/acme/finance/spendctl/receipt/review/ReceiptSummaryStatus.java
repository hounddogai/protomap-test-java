package com.acme.finance.spendctl.receipt.review;

/** Where a receipt summary is in its life cycle. */
public enum ReceiptSummaryStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ReceiptSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
