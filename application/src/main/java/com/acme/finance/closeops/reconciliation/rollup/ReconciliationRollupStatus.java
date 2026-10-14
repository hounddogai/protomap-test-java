package com.acme.finance.closeops.reconciliation.rollup;

/** Where a reconciliation rollup is in its life cycle. */
public enum ReconciliationRollupStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ReconciliationRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
