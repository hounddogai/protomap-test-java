package com.acme.finance.leasing.renewal.window;

/** Where a renewal mapping is in its life cycle. */
public enum RenewalMappingStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RenewalMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
