package com.acme.finance.credit.creditline.milestone;

/** Where a credit line review is in its life cycle. */
public enum CreditLineReviewStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CreditLineReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
