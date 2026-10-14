package com.acme.finance.leasing.renewal.reservation;

/** Where a pending renewal review is in its life cycle. */
public enum PendingRenewalReviewStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PendingRenewalReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
