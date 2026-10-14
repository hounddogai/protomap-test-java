package com.acme.finance.closeops.reconciliation.agreement;

/** Where a reconciliation snapshot is in its life cycle. */
public enum ReconciliationSnapshotStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ReconciliationSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
