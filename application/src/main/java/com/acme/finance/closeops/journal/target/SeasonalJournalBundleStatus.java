package com.acme.finance.closeops.journal.target;

/** Where a seasonal journal bundle is in its life cycle. */
public enum SeasonalJournalBundleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SeasonalJournalBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
