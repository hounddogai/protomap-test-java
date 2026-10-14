package com.acme.finance.spendctl.purchasecard.review;

/** Where a purchase card review is in its life cycle. */
public enum PurchaseCardReviewStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PurchaseCardReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
