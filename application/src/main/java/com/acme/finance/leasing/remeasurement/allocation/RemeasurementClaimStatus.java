package com.acme.finance.leasing.remeasurement.allocation;

/** Where a remeasurement claim is in its life cycle. */
public enum RemeasurementClaimStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RemeasurementClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
