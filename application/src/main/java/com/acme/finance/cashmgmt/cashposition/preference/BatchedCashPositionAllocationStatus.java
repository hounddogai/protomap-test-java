package com.acme.finance.cashmgmt.cashposition.preference;

/** Where a batched cash position allocation is in its life cycle. */
public enum BatchedCashPositionAllocationStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    BatchedCashPositionAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
