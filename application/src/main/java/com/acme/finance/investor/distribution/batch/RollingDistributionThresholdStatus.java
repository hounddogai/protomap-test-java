package com.acme.finance.investor.distribution.batch;

/** Where a rolling distribution threshold is in its life cycle. */
public enum RollingDistributionThresholdStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RollingDistributionThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
