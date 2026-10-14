package com.acme.finance.spendctl.spendlimit.estimate;

/** Where a spend limit estimate is in its life cycle. */
public enum SpendLimitEstimateStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SpendLimitEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
