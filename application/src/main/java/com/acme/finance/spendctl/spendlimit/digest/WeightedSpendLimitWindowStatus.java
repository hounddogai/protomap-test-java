package com.acme.finance.spendctl.spendlimit.digest;

/** Where a weighted spend limit window is in its life cycle. */
public enum WeightedSpendLimitWindowStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    WeightedSpendLimitWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
