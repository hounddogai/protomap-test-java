package com.acme.finance.closeops.journal.journalmapping;

/** Where a tiered journal forecast is in its life cycle. */
public enum TieredJournalForecastStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    TieredJournalForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
