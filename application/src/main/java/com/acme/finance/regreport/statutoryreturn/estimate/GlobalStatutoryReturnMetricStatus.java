package com.acme.finance.regreport.statutoryreturn.estimate;

/** Where a global statutory return metric is in its life cycle. */
public enum GlobalStatutoryReturnMetricStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    GlobalStatutoryReturnMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
