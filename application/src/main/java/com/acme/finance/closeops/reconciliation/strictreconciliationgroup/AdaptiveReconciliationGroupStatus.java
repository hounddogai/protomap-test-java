package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

/** Where a adaptive reconciliation group is in its life cycle. */
public enum AdaptiveReconciliationGroupStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AdaptiveReconciliationGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
