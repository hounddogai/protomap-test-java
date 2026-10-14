package com.acme.finance.fpna.variance.variancethreshold;

/** Where a scheduled variance threshold is in its life cycle. */
public enum ScheduledVarianceThresholdStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ScheduledVarianceThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
