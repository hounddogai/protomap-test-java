package com.acme.finance.leasing.remeasurement.quota;

/** Where a rolling remeasurement plan is in its life cycle. */
public enum RollingRemeasurementPlanStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RollingRemeasurementPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
