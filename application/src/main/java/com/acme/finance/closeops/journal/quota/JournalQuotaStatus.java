package com.acme.finance.closeops.journal.quota;

/** Where a journal quota is in its life cycle. */
public enum JournalQuotaStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    JournalQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
