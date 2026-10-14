package com.acme.finance.closeops.reconciliation.milestone;

/** Where a reconciliation milestone is in its life cycle. */
public enum ReconciliationMilestoneStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ReconciliationMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
