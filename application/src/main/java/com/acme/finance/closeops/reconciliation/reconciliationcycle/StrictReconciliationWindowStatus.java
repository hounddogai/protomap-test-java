package com.acme.finance.closeops.reconciliation.reconciliationcycle;

/** Where a strict reconciliation window is in its life cycle. */
public enum StrictReconciliationWindowStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    StrictReconciliationWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
