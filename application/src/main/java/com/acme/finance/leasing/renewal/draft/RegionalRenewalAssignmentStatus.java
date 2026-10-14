package com.acme.finance.leasing.renewal.draft;

/** Where a regional renewal assignment is in its life cycle. */
public enum RegionalRenewalAssignmentStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RegionalRenewalAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
