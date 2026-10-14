package com.acme.finance.revrec.standaloneprice.pricewindow;

/** Where a standalone price baseline is in its life cycle. */
public enum StandalonePriceBaselineStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    StandalonePriceBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
