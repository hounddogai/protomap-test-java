package com.acme.finance.investor.capitalcall.policy;

/** Where a strict capital call override is in its life cycle. */
public enum StrictCapitalCallOverrideStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    StrictCapitalCallOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
