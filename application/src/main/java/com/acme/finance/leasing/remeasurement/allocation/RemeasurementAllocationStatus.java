package com.acme.finance.leasing.remeasurement.allocation;

/** Where a remeasurement allocation is in its life cycle. */
public enum RemeasurementAllocationStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RemeasurementAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
