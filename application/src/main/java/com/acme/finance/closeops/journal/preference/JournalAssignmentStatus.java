package com.acme.finance.closeops.journal.preference;

/** Where a journal assignment is in its life cycle. */
public enum JournalAssignmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    JournalAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
