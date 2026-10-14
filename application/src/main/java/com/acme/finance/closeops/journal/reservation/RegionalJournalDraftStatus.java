package com.acme.finance.closeops.journal.reservation;

/** Where a regional journal draft is in its life cycle. */
public enum RegionalJournalDraftStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RegionalJournalDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
