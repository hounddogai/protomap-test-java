package com.acme.finance.closeops.journal.schedule;

/** Where a legacy journal draft is in its life cycle. */
public enum LegacyJournalDraftStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LegacyJournalDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
