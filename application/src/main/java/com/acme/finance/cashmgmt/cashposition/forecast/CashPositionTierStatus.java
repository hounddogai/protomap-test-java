package com.acme.finance.cashmgmt.cashposition.forecast;

/** Where a cash position tier is in its life cycle. */
public enum CashPositionTierStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CashPositionTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
