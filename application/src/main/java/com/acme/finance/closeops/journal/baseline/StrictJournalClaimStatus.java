package com.acme.finance.closeops.journal.baseline;

/** Where a strict journal claim is in its life cycle. */
public enum StrictJournalClaimStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    StrictJournalClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
