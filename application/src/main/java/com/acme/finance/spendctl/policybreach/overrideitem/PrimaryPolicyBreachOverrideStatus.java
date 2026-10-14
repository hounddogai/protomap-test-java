package com.acme.finance.spendctl.policybreach.overrideitem;

/** Where a primary policy breach override is in its life cycle. */
public enum PrimaryPolicyBreachOverrideStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PrimaryPolicyBreachOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
