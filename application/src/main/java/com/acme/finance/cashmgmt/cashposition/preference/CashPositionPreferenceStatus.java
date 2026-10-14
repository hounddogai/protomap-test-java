package com.acme.finance.cashmgmt.cashposition.preference;

/** Where a cash position preference is in its life cycle. */
public enum CashPositionPreferenceStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CashPositionPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
