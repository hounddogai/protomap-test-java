package com.acme.finance.closeops.reconciliation.cycle;

/** Where a global reconciliation summary is in its life cycle. */
public enum GlobalReconciliationSummaryStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    GlobalReconciliationSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
