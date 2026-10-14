package com.acme.finance.revrec.standaloneprice.window;

/** Where a standalone price review is in its life cycle. */
public enum StandalonePriceReviewStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    StandalonePriceReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
