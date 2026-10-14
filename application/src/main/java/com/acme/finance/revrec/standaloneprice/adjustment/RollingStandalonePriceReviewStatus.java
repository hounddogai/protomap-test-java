package com.acme.finance.revrec.standaloneprice.adjustment;

/** Where a rolling standalone price review is in its life cycle. */
public enum RollingStandalonePriceReviewStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RollingStandalonePriceReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
