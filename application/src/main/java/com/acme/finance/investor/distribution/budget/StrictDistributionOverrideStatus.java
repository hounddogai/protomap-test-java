package com.acme.finance.investor.distribution.budget;

/** Where a strict distribution override is in its life cycle. */
public enum StrictDistributionOverrideStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    StrictDistributionOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
