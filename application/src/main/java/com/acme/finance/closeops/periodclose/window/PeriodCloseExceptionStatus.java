package com.acme.finance.closeops.periodclose.window;

/** Where a period close exception is in its life cycle. */
public enum PeriodCloseExceptionStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PeriodCloseExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
