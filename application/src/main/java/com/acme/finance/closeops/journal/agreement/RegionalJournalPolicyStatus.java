package com.acme.finance.closeops.journal.agreement;

/** Where a regional journal policy is in its life cycle. */
public enum RegionalJournalPolicyStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    RegionalJournalPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
