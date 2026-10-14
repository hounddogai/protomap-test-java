package com.acme.finance.closeops.reconciliation.bundle;

/** Where a lenient reconciliation baseline is in its life cycle. */
public enum LenientReconciliationBaselineStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LenientReconciliationBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
