package com.acme.finance.taxops.taxreturn.returngroup;

/** Where a rolling tax return group is in its life cycle. */
public enum RollingTaxReturnGroupStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RollingTaxReturnGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
