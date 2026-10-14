package com.acme.finance.closeops.journal.baseline;

/** Where a adaptive journal quota is in its life cycle. */
public enum AdaptiveJournalQuotaStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    AdaptiveJournalQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
