package com.acme.finance.investor.fund.fundsnapshot;

/** Where a strict fund snapshot is in its life cycle. */
public enum StrictFundSnapshotStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    StrictFundSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
