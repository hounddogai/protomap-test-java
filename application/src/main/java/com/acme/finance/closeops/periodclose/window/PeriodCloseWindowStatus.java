package com.acme.finance.closeops.periodclose.window;

/** Where a period close window is in its life cycle. */
public enum PeriodCloseWindowStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PeriodCloseWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
