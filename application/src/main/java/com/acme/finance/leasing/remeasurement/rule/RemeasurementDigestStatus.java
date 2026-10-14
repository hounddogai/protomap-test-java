package com.acme.finance.leasing.remeasurement.rule;

/** Where a remeasurement digest is in its life cycle. */
public enum RemeasurementDigestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RemeasurementDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
