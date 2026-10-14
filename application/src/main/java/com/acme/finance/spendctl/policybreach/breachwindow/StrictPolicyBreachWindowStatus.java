package com.acme.finance.spendctl.policybreach.breachwindow;

/** Where a strict policy breach window is in its life cycle. */
public enum StrictPolicyBreachWindowStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    StrictPolicyBreachWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
