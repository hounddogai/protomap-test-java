package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

/** Where a batched reconciliation plan is in its life cycle. */
public enum BatchedReconciliationPlanStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    BatchedReconciliationPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
