package com.acme.finance.investor.capitalcall.cycle;

/** Where a capital call allocation is in its life cycle. */
public enum CapitalCallAllocationStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CapitalCallAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
