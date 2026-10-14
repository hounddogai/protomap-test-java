package com.acme.finance.leasing.renewal.claim;

/** Where a renewal profile is in its life cycle. */
public enum RenewalProfileStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RenewalProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
