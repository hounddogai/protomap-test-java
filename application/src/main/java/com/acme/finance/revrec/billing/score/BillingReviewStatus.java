package com.acme.finance.revrec.billing.score;

/** Where a billing review is in its life cycle. */
public enum BillingReviewStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BillingReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
