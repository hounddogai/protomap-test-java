package com.acme.finance.closeops.journal.mapping;

/** Where a tiered journal summary is in its life cycle. */
public enum TieredJournalSummaryStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TieredJournalSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
