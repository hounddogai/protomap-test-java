package com.acme.finance.closeops.journal.milestone;

/** Where a journal preference is in its life cycle. */
public enum JournalPreferenceStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    JournalPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
