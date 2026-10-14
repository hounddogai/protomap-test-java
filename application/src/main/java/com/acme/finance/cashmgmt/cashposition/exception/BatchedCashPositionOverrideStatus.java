package com.acme.finance.cashmgmt.cashposition.exception;

/** Where a batched cash position override is in its life cycle. */
public enum BatchedCashPositionOverrideStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    BatchedCashPositionOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
