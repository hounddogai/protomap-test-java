package com.acme.finance.taxops.filing.cycle;

/** Where a global filing cycle is in its life cycle. */
public enum GlobalFilingCycleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    GlobalFilingCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
