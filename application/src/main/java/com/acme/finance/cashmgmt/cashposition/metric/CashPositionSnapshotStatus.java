package com.acme.finance.cashmgmt.cashposition.metric;

/** Where a cash position snapshot is in its life cycle. */
public enum CashPositionSnapshotStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CashPositionSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
