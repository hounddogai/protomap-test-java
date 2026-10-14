package com.acme.finance.revrec.standaloneprice.bundle;

/** Where a standalone price segment is in its life cycle. */
public enum StandalonePriceSegmentStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    StandalonePriceSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
