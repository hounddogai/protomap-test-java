package com.acme.finance.taxops.taxlot.review;

/** Where a pending tax lot review is in its life cycle. */
public enum PendingTaxLotReviewStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PendingTaxLotReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
