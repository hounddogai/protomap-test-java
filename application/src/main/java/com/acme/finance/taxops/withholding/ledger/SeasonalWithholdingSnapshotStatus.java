package com.acme.finance.taxops.withholding.ledger;

/** Where a seasonal withholding snapshot is in its life cycle. */
public enum SeasonalWithholdingSnapshotStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SeasonalWithholdingSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
