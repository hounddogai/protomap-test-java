package com.acme.finance.cashmgmt.cashposition.draft;

/** Where a lenient cash position score is in its life cycle. */
public enum LenientCashPositionScoreStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LenientCashPositionScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
