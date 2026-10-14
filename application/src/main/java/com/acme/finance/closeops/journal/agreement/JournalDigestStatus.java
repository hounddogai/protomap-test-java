package com.acme.finance.closeops.journal.agreement;

/** Where a journal digest is in its life cycle. */
public enum JournalDigestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    JournalDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
