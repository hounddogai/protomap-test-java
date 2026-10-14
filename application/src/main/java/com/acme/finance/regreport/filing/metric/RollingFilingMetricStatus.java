package com.acme.finance.regreport.filing.metric;

/** Where a rolling filing metric is in its life cycle. */
public enum RollingFilingMetricStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RollingFilingMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
