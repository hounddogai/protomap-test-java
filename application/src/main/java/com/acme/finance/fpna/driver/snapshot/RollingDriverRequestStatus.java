package com.acme.finance.fpna.driver.snapshot;

/** Where a rolling driver request is in its life cycle. */
public enum RollingDriverRequestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RollingDriverRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
