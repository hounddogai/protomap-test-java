package com.acme.finance.leasing.remeasurement.policy;

/** Where a remeasurement summary is in its life cycle. */
public enum RemeasurementSummaryStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RemeasurementSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
