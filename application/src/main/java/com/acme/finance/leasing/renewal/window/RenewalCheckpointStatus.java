package com.acme.finance.leasing.renewal.window;

/** Where a renewal checkpoint is in its life cycle. */
public enum RenewalCheckpointStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RenewalCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
