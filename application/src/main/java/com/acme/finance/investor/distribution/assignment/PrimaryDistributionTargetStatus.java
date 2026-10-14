package com.acme.finance.investor.distribution.assignment;

/** Where a primary distribution target is in its life cycle. */
public enum PrimaryDistributionTargetStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PrimaryDistributionTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
