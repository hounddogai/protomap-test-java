package com.acme.finance.closeops.journal.milestone;

/** Where a journal milestone is in its life cycle. */
public enum JournalMilestoneStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    JournalMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
