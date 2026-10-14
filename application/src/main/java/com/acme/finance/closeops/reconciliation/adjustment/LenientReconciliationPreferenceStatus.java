package com.acme.finance.closeops.reconciliation.adjustment;

/** Where a lenient reconciliation preference is in its life cycle. */
public enum LenientReconciliationPreferenceStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LenientReconciliationPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
