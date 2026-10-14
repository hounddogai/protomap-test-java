package com.acme.finance.leasing.renewal.draft;

/** Where a default renewal assignment is in its life cycle. */
public enum DefaultRenewalAssignmentStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    DefaultRenewalAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
