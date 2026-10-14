package com.acme.finance.cashmgmt.cashposition.audit;

/** Where a global cash position snapshot is in its life cycle. */
public enum GlobalCashPositionSnapshotStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    GlobalCashPositionSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
