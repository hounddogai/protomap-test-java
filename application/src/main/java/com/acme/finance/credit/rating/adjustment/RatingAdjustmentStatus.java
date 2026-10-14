package com.acme.finance.credit.rating.adjustment;

/** Where a rating adjustment is in its life cycle. */
public enum RatingAdjustmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RatingAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
