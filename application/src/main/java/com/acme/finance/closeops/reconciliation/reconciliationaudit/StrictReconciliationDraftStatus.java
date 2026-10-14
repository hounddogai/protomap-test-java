package com.acme.finance.closeops.reconciliation.reconciliationaudit;

/** Where a strict reconciliation draft is in its life cycle. */
public enum StrictReconciliationDraftStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StrictReconciliationDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
