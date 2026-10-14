package com.acme.finance.closeops.periodclose.agreement;

/** Where a lenient period close rule is in its life cycle. */
public enum LenientPeriodCloseRuleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LenientPeriodCloseRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
