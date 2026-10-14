package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

/** Where a legacy reconciliation milestone is in its life cycle. */
public enum LegacyReconciliationMilestoneStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LegacyReconciliationMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
