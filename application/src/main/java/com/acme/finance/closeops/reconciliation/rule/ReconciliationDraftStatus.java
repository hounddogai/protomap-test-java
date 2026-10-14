package com.acme.finance.closeops.reconciliation.rule;

/** Where a reconciliation draft is in its life cycle. */
public enum ReconciliationDraftStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ReconciliationDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
