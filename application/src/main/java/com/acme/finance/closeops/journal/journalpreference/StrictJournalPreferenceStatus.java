package com.acme.finance.closeops.journal.journalpreference;

/** Where a strict journal preference is in its life cycle. */
public enum StrictJournalPreferenceStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    StrictJournalPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
