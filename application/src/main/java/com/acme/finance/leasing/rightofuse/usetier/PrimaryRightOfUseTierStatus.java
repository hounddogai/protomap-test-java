package com.acme.finance.leasing.rightofuse.usetier;

/** Where a primary right of use tier is in its life cycle. */
public enum PrimaryRightOfUseTierStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PrimaryRightOfUseTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
