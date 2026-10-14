package com.acme.finance.leasing.remeasurement.allocation;

/** Where a remeasurement budget is in its life cycle. */
public enum RemeasurementBudgetStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RemeasurementBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
