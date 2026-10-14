package com.acme.finance.investor.capitalcall.cycle;

/** Where a legacy capital call cycle is in its life cycle. */
public enum LegacyCapitalCallCycleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LegacyCapitalCallCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
