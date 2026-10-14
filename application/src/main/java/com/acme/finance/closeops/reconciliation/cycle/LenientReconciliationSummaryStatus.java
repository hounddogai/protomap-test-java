package com.acme.finance.closeops.reconciliation.cycle;

/** Where a lenient reconciliation summary is in its life cycle. */
public enum LenientReconciliationSummaryStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LenientReconciliationSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
