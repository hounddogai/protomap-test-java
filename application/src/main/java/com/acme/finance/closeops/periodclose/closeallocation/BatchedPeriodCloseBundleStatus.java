package com.acme.finance.closeops.periodclose.closeallocation;

/** Where a batched period close bundle is in its life cycle. */
public enum BatchedPeriodCloseBundleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    BatchedPeriodCloseBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
