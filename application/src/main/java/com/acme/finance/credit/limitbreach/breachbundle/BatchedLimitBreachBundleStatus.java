package com.acme.finance.credit.limitbreach.breachbundle;

/** Where a batched limit breach bundle is in its life cycle. */
public enum BatchedLimitBreachBundleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    BatchedLimitBreachBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
