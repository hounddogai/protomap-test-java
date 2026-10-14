package com.acme.finance.regreport.statutoryreturn.entry;

/** Where a rolling statutory return threshold is in its life cycle. */
public enum RollingStatutoryReturnThresholdStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RollingStatutoryReturnThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
