package com.acme.finance.fpna.variance.threshold;

/** Where a primary variance threshold is in its life cycle. */
public enum PrimaryVarianceThresholdStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PrimaryVarianceThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
