package com.acme.finance.closeops.journal.journalforecast;

/** Where a seasonal journal forecast is in its life cycle. */
public enum SeasonalJournalForecastStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    SeasonalJournalForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
