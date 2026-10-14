package com.acme.finance.credit.creditline.profile;

/** Where a default credit line assignment is in its life cycle. */
public enum DefaultCreditLineAssignmentStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    DefaultCreditLineAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
