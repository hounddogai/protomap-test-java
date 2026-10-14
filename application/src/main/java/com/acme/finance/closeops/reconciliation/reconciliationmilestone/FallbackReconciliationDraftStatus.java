package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

/** Where a fallback reconciliation draft is in its life cycle. */
public enum FallbackReconciliationDraftStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    FallbackReconciliationDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
