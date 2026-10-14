package com.acme.finance.leasing.remeasurement.rollup;

/** Where a remeasurement notice is in its life cycle. */
public enum RemeasurementNoticeStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RemeasurementNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
