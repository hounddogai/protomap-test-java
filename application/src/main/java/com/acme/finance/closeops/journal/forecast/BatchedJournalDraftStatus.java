package com.acme.finance.closeops.journal.forecast;

/** Where a batched journal draft is in its life cycle. */
public enum BatchedJournalDraftStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BatchedJournalDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
