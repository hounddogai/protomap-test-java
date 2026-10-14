package com.acme.finance.taxops.taxlot.plan;

/** Where a tax lot snapshot is in its life cycle. */
public enum TaxLotSnapshotStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    TaxLotSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
