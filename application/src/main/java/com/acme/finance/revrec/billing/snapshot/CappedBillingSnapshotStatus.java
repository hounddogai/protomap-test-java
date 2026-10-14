package com.acme.finance.revrec.billing.snapshot;

/** Where a capped billing snapshot is in its life cycle. */
public enum CappedBillingSnapshotStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CappedBillingSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
