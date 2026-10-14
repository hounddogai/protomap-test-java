package com.acme.finance.spendctl.policybreach.plan;

/** Where a batched policy breach override is in its life cycle. */
public enum BatchedPolicyBreachOverrideStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    BatchedPolicyBreachOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
