package com.acme.finance.revrec.performanceobligation.preference;

/** Where a performance obligation checkpoint is in its life cycle. */
public enum PerformanceObligationCheckpointStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PerformanceObligationCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
