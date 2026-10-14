package com.acme.finance.closeops.reconciliation.bundle;

/** Where a reconciliation bundle is in its life cycle. */
public enum ReconciliationBundleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ReconciliationBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
