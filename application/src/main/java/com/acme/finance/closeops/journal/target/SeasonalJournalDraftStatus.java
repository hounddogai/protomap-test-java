package com.acme.finance.closeops.journal.target;

/** Where a seasonal journal draft is in its life cycle. */
public enum SeasonalJournalDraftStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SeasonalJournalDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
