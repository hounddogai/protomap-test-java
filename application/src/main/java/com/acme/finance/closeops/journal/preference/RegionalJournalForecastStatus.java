package com.acme.finance.closeops.journal.preference;

/** Where a regional journal forecast is in its life cycle. */
public enum RegionalJournalForecastStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RegionalJournalForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
