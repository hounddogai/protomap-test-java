package com.acme.finance.closeops.journal.target;

/** Where a pending journal digest is in its life cycle. */
public enum PendingJournalDigestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PendingJournalDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
