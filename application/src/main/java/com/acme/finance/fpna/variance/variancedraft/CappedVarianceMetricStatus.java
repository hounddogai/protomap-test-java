package com.acme.finance.fpna.variance.variancedraft;

/** Where a capped variance metric is in its life cycle. */
public enum CappedVarianceMetricStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CappedVarianceMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
