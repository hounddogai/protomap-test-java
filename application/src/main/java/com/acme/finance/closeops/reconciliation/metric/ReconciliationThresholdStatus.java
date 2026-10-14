package com.acme.finance.closeops.reconciliation.metric;

/** Where a reconciliation threshold is in its life cycle. */
public enum ReconciliationThresholdStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ReconciliationThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
