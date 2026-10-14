package com.acme.finance.leasing.remeasurement.quota;

/** Where a remeasurement quota is in its life cycle. */
public enum RemeasurementQuotaStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RemeasurementQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
