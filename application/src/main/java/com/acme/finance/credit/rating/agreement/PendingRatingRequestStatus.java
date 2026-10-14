package com.acme.finance.credit.rating.agreement;

/** Where a pending rating request is in its life cycle. */
public enum PendingRatingRequestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PendingRatingRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
