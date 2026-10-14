package com.acme.finance.spendctl.receipt.review;

/** Where a primary receipt review is in its life cycle. */
public enum PrimaryReceiptReviewStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PrimaryReceiptReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
