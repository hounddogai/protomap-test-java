package com.acme.finance.investor.capitalcall.milestone;

/** Where a global capital call slot is in its life cycle. */
public enum GlobalCapitalCallSlotStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    GlobalCapitalCallSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
