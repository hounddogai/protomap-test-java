package com.acme.finance.spendctl.policybreach.metric;

/** Where a policy breach group is in its life cycle. */
public enum PolicyBreachGroupStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PolicyBreachGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
