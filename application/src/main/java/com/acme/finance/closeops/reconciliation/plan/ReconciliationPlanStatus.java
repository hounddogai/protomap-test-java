package com.acme.finance.closeops.reconciliation.plan;

/** Where a reconciliation plan is in its life cycle. */
public enum ReconciliationPlanStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ReconciliationPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
