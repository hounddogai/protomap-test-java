package com.acme.finance.closeops.reconciliation.threshold;

/** Where a fallback reconciliation request is in its life cycle. */
public enum FallbackReconciliationRequestStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    FallbackReconciliationRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
