package com.acme.finance.closeops.journal.schedule;

/** Where a adaptive journal audit is in its life cycle. */
public enum AdaptiveJournalAuditStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AdaptiveJournalAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
