package com.acme.finance.investor.allocation.item;

/** Where a legacy allocation baseline is in its life cycle. */
public enum LegacyAllocationBaselineStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LegacyAllocationBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
