package com.acme.finance.closeops.journal.journalmapping;

/** Where a journal group is in its life cycle. */
public enum JournalGroupStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    JournalGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
