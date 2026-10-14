package com.acme.finance.cashmgmt.cashposition.metric;

/** Where a cash position metric is in its life cycle. */
public enum CashPositionMetricStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CashPositionMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
