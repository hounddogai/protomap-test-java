package com.acme.finance.taxops.taxreturn.snapshot;

/** Where a tax return profile is in its life cycle. */
public enum TaxReturnProfileStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    TaxReturnProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
