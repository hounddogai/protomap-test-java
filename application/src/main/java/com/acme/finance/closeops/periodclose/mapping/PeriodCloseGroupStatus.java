package com.acme.finance.closeops.periodclose.mapping;

/** Where a period close group is in its life cycle. */
public enum PeriodCloseGroupStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PeriodCloseGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
