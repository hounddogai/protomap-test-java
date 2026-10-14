package com.acme.finance.credit.limitbreach.milestone;

/** Where a primary limit breach checkpoint is in its life cycle. */
public enum PrimaryLimitBreachCheckpointStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PrimaryLimitBreachCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
