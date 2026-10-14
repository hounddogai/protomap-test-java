package com.acme.finance.closeops.journal.forecast;

/** Where a rolling journal forecast is in its life cycle. */
public enum RollingJournalForecastStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RollingJournalForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
