package com.acme.finance.credit.limitbreach.milestone;

/** Where a limit breach exception is in its life cycle. */
public enum LimitBreachExceptionStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LimitBreachExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
