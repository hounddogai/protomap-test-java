package com.acme.finance.credit.limitbreach.metric;

/** Where a limit breach audit is in its life cycle. */
public enum LimitBreachAuditStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LimitBreachAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
