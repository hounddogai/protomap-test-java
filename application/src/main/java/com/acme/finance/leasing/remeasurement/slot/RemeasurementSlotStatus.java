package com.acme.finance.leasing.remeasurement.slot;

/** Where a remeasurement slot is in its life cycle. */
public enum RemeasurementSlotStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RemeasurementSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
