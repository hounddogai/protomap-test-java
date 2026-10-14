package com.acme.finance.closeops.reconciliation.budget;

/** Where a reconciliation summary is in its life cycle. */
public enum ReconciliationSummaryStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ReconciliationSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
