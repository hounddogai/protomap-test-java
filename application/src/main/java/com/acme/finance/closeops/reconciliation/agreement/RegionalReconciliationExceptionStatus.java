package com.acme.finance.closeops.reconciliation.agreement;

/** Where a regional reconciliation exception is in its life cycle. */
public enum RegionalReconciliationExceptionStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RegionalReconciliationExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
